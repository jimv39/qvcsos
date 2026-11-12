/*   Copyright 2004-2026 Jim Voris
 *
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 */
package com.qumasoft.qvcslib;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Workfile Directory Manager. Keep track of the workfiles for a given directory.
 *
 * @author Jim Voris
 */
public final class WorkfileDirectoryManager implements WorkfileDirectoryManagerInterface {
    // Create our logger object
    private static final Logger LOGGER = LoggerFactory.getLogger(WorkfileDirectoryManager.class);

    private final String directoryName;
    private File directory;
    // The container for our workfile information.
    private final Map<String, WorkfileInfoInterface> workfileMap = Collections.synchronizedMap(new TreeMap<>());
    private ArchiveDirManagerInterface archiveDirManager = null;
    private DirectoryManager directoryManager = null;
    private boolean changesInCollectionFlag = false;

    /**
     * Creates a new instance of WorkfileDirectoryManager.
     * @param workfileDirectory the workfile directory.
     * @param archiveManager the archive directory manager for the associated archive directory manager.
     * @param dirManager the directory manager for the associated DirectoryManager.
     */
    public WorkfileDirectoryManager(String workfileDirectory, ArchiveDirManagerInterface archiveManager, DirectoryManager dirManager) {
        directoryName = workfileDirectory;
        archiveDirManager = archiveManager;
        directoryManager = dirManager;
        initDirectory();
    }

    private void initDirectory() {
        try {
            directory = new File(directoryName);
            File[] fileList = directory.listFiles();
            if (fileList == null) {
                return;
            }
            for (File workFile : fileList) {
                if (workFile.isDirectory()) {
                    continue;
                }
                Path file = Paths.get(workFile.getAbsolutePath());
                boolean isSymbolicLink = Files.isSymbolicLink(file);
                if (isSymbolicLink) {
                    LOGGER.info("Skipping symbolic linked file: [{}]", workFile.getAbsolutePath());
                    continue;
                }
                if (QvcsosClientIgnoreManager.getInstance().ignoreFile(this.archiveDirManager.getAppendedPath(), workFile)) {
                    LOGGER.debug("Ignoring file: [{}] due to an entry in .qvcsosignore", workFile.getAbsolutePath());
                    continue;
                }
                try {
                    boolean binaryFileFlag = false;
                    ArchiveInfoInterface archiveInfo = archiveDirManager.getArchiveInfo(workFile.getName());
                    if (archiveInfo != null) {
                        binaryFileFlag = archiveInfo.getAttributes().getIsBinaryfile();
                    }
                    WorkfileInfo workfileInfo = new WorkfileInfo(workFile, binaryFileFlag, archiveDirManager.getProjectName(), archiveDirManager.getBranchName());
                    if (archiveInfo != null) {
                        workfileInfo.setFilenameId(archiveInfo.getFilenameId());
                    }
                    workfileMap.put(workfileInfo.getShortWorkfileName(), workfileInfo);
                } catch (IOException e) {
                    // Log the exception.  There isn't anything we can do about it.
                    LOGGER.warn("IOException when creating workfile information for [{}]", workFile.getAbsolutePath());
                }
            }
        } catch (Exception e) {
            LOGGER.warn("Failed to initialize workfile directory: " + directoryName + ". Caught exception: " + e.getLocalizedMessage());
        }
    }

    /**
     * {@inheritDoc}
     * @return
     */
    @Override
    public Collection<WorkfileInfoInterface> getWorkfileCollection() {
        return workfileMap.values();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getWorkfileDirectory() {
        return directoryName;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateWorkfileInfo(WorkfileInfoInterface workfileInfo) throws QVCSException {
        workfileMap.put(workfileInfo.getShortWorkfileName(), workfileInfo);
        MergedInfoInterface mergedInfo = directoryManager.getMergedInfo(workfileInfo.getShortWorkfileName());
        if (mergedInfo != null) {
            mergedInfo.setWorkfileInfo(workfileInfo);
            // Update the workfile digest.
            WorkfileDigestManager.getInstance().updateWorkfileDigest(workfileInfo);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public synchronized void refresh() {
        FilterNoDirectories filterNoDirectories = new FilterNoDirectories();
        File refreshDirectory = new File(directoryName);
        File[] fileList = refreshDirectory.listFiles(filterNoDirectories);
        if (fileList != null && (fileList.length == workfileMap.size())) {
            for (File newFile : fileList) {
                WorkfileInfoInterface workfileInfoFromMap = workfileMap.get(newFile.getName());
                if (workfileInfoFromMap.getWorkfileSize() != newFile.length()) {
                    setChangesInCollectionFlag(true);
                    break;
                }
                if (workfileInfoFromMap.getWorkfileLastChangedDate().getTime() != newFile.lastModified()) {
                    setChangesInCollectionFlag(true);
                    break;
                }
            }
        } else {
            setChangesInCollectionFlag(true);
            reportSizeDifferences(fileList);
        }
        if (getChangesInCollectionFlag()) {
            workfileMap.clear();
            initDirectory();
        }
    }

    /**
     * Does the workfile directory exist.
     * @return true if it exists; false otherwise.
     */
    public boolean directoryExists() {
        File dir = new File(directoryName);
        return dir.exists();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean createDirectory() {
        boolean createdDirectory = false;
        if (!directoryExists()) {
            File dir = new File(directoryName);
            if (!dir.exists()) {
                if (!dir.mkdirs()) {
                    LOGGER.warn("Failed to create archive directory: " + dir.getAbsolutePath());
                    return false;
                } else {
                    createdDirectory = true;
                }
            }
        }
        return createdDirectory;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public synchronized WorkfileInfoInterface lookupWorkfileInfo(String shortWorkfileName) {
        WorkfileInfoInterface workfileInfo = workfileMap.get(shortWorkfileName);
        return workfileInfo;
    }

    /**
     * Get the changes in collection flag. This returns true if there have been
     * any changes in any of the files in this directory.
     * @return true if there have been changes in files for this directory.
     */
    @Override
    public boolean getChangesInCollectionFlag() {
        return changesInCollectionFlag;
    }

    /**
     * Set the changes in collection flag.
     * @param flag the value for the changes in collection flag;
     */
    @Override
    public void setChangesInCollectionFlag(boolean flag) {
        changesInCollectionFlag = flag;
    }

    private void reportSizeDifferences(File[] fileList) {
        if (fileList != null) {
            for (File file : fileList) {
                WorkfileInfoInterface workfileInfo = workfileMap.get(file.getName());
                if (workfileInfo == null) {
                    LOGGER.warn("File missing from map: [" + file.getName() + "]");
                }
            }
        }
    }

    class FilterNoDirectories implements FileFilter {

        @Override
        public boolean accept(File pathname) {
            boolean flag = false;
            try {
                boolean ignoreFileFlag = false;
                QvcsosClientIgnoreManager ignoreManager = QvcsosClientIgnoreManager.getInstance();
                boolean isLink = !pathname.getAbsolutePath().equals(pathname.getCanonicalPath());
                if (!isLink && pathname.isFile()) {
                    ignoreFileFlag = ignoreManager.ignoreFile(WorkfileDirectoryManager.this.archiveDirManager.getAppendedPath(), pathname);
                    if (!ignoreFileFlag) {
                        flag = true;
                    }
                }
            } catch (IOException e) {
                LOGGER.warn("Accept failed for directory: [" + directoryName + "]. Caught exception: " + e.getLocalizedMessage());
            } finally {
                return flag;
            }
        }
    }
}

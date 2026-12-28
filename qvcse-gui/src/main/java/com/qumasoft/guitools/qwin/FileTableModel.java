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
package com.qumasoft.guitools.qwin;

import static com.qumasoft.guitools.qwin.QWinUtility.warnProblem;
import com.qumasoft.guitools.qwin.dialog.ParentChildProgressDialog;
import com.qumasoft.guitools.qwin.operation.OperationBaseClass;
import com.qumasoft.qvcslib.ClientTransactionManager;
import com.qumasoft.qvcslib.CommonLabel;
import com.qumasoft.qvcslib.DirectoryManagerInterface;
import com.qumasoft.qvcslib.MergedInfoInterface;
import com.qumasoft.qvcslib.QVCSConstants;
import com.qumasoft.qvcslib.QVCSRuntimeException;
import com.qumasoft.qvcslib.Utility;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/**
 * File table model.
 *
 * @author Jim Voris
 */
public class FileTableModel extends AbstractFileTableModel {
    private static final long serialVersionUID = 5105921748667131281L;

    private final DecimalFormat longFormatter;
    private final DecimalFormat sizeFormatter;
    private final ImageIcon[] fileIcons;
    private final ImageIcon[] workfileIcons;
    private final JLabel jLabel;
    private Map<Comparable, MergedInfoInterface> sortedMap;
    private ArrayList<MergedInfoInterface> arrayList;
    private final AtomicInteger workerThreadCounter = new AtomicInteger(0);

    /**
     * Default constructor for FileTable Model.
     */
    public FileTableModel() {
        this.jLabel = new JLabel();
        this.workfileIcons = new ImageIcon[]{new ImageIcon(ClassLoader.getSystemResource("images/workfile.png"), "Not controlled file")};
        this.fileIcons = new ImageIcon[] {
            new ImageIcon(ClassLoader.getSystemResource("images/file.png"), "Normal file"),
            new ImageIcon(ClassLoader.getSystemResource("images/filegreen.png"), "Normal file"),
            new ImageIcon(ClassLoader.getSystemResource("images/fileyellow.png"), "Normal file"),
            new ImageIcon(ClassLoader.getSystemResource("images/filedelta.png"), "Normal file")
        };
        this.sizeFormatter = new DecimalFormat("###,###,###,###,###");
        this.longFormatter = new DecimalFormat("000000000000");
    }

    /**
     * Returns the number of records managed by the data source object. A <B>JTable</B> uses this method to determine how many rows it should create and display. This method should
     * be quick, as it is called by <B>JTable</B> quite frequently.
     *
     * @return the number or rows in the model
     * @see #getColumnCount
     */
    @Override
    public synchronized int getRowCount() {
        int rowCount = 0;
        if (sortedMap != null) {
            rowCount = sortedMap.size();
        }
        return rowCount;
    }

    /**
     * Returns the number of columns managed by the data source object. A <B>JTable</B> uses this method to determine how many columns it should create and display on
     * initialization.
     *
     * @return the number or columns in the model
     * @see #getRowCount
     */
    @Override
    public int getColumnCount() {
        return getColumnTitleStrings().length;
    }

    /**
     * Returns the name of the column at <i>columnIndex</i>. This is used to initialize the table's column header name. Note, this name does not need to be unique. Two columns on a
     * table can have the same name.
     *
     * @param columnIndex the index of column
     * @return the name of the column
     */
    @Override
    public String getColumnName(int columnIndex) {
        return getColumnTitleStrings()[columnIndex];
    }

    /**
     * Returns the lowest common denominator Class in the column. This is used by the table to set up a default renderer and editor for the column.
     * @param columnIndex the column that we're interested in.
     * @return the common ancestor class of the object values in the model.
     */
    @Override
    public Class getColumnClass(int columnIndex) {
        return javax.swing.JLabel.class;
    }

    /**
     * Returns an attribute value for the cell at <I>columnIndex</I> and <I>rowIndex</I>.
     *
     * @param rowIndex the row whose value is to be looked up
     * @param columnIndex the column whose value is to be looked up
     * @return the value Object at the specified cell
     */
    @Override
    public synchronized Object getValueAt(int rowIndex, int columnIndex) {
        jLabel.setText("");
        jLabel.setIcon(null);

        if (getDirectoryManagers() == null) {
            return jLabel;
        }

        if (getIsDirectoryManagersChanged()) {
            setDirectoryManagers(getDirectoryManagers(), false, false);
        }

        if (rowIndex >= arrayList.size()) {
            return jLabel;
        }

        MergedInfoInterface mergedInfo = getMergedInfo(rowIndex);
        // The following line needs to stay.
        FilteredFileTableModel filteredFileTableModel = (FilteredFileTableModel) QWinFrame.getQWinFrame().getRightFilePane().getModel();

        switch (columnIndex) {
            case FILENAME_COLUMN_INDEX:
                jLabel.setText(mergedInfo.getShortWorkfileName());
                jLabel.setIcon(deduceFileGraphic(mergedInfo));
                break;
            case FILE_STATUS_COLUMN_INDEX:
                jLabel.setText(mergedInfo.getStatusString());
                jLabel.setIcon(null);
                break;
            case LASTCHECKIN_COLUMN_INDEX:
                String lastCheckInDateString;
                if (mergedInfo.getArchiveInfo() != null) {
                    lastCheckInDateString = (new Date(mergedInfo.getLastCheckInDate().getTime())).toString();
                    QWinFrame.getQWinFrame().setMaximumCommitId(mergedInfo.getCommitId());
                } else {
                    lastCheckInDateString = "";
                }
                jLabel.setText(lastCheckInDateString);
                jLabel.setIcon(null);
                break;
            case FILESIZE_COLUMN_INDEX:
                if (mergedInfo.getWorkfile() != null) {
                    String formattedSize = sizeFormatter.format(mergedInfo.getWorkfileSize());
                    jLabel.setText(formattedSize);
                } else {
                    jLabel.setText("");
                }
                jLabel.setIcon(null);
                break;
            case LASTEDITBY_COLUMN_INDEX:
                jLabel.setText(mergedInfo.getLastEditBy());
                jLabel.setIcon(null);
                break;
            case APPENDED_PATH_INDEX:
                jLabel.setText(mergedInfo.getArchiveDirManager().getAppendedPath());
                jLabel.setIcon(null);
                break;
            case FILE_LABELS_INDEX:
                jLabel.setText(formatLabelColumn(mergedInfo));
                jLabel.setIcon(null);
                break;

            default:
                throw new QVCSRuntimeException("Invalid column index: [" + columnIndex + "]");
        }

        return jLabel;
    }

    @Override
    public synchronized MergedInfoInterface getMergedInfo(int index) {
        MergedInfoInterface mergedInfo = null;
        if (index < arrayList.size()) {
            mergedInfo = arrayList.get(index);
        }
        return mergedInfo;
    }

    ArrayList getSortedCollection() {
        return arrayList;
    }

    private boolean getIsDirectoryManagersChanged() {
        boolean retVal = false;
        if (getDirectoryManagers() != null) {
            for (DirectoryManagerInterface directoryManager : getDirectoryManagers()) {
                if (directoryManager.getHasChanged()) {
                    retVal = true;
                    break;
                }
            }
        }
        return retVal;
    }

    private javax.swing.ImageIcon deduceFileGraphic(MergedInfoInterface mergedInfo) {
        List<String> fileLabelList = mergedInfo.getLabelList();
        if (QWinFrame.getQWinFrame().getCurrentRemoteProperties().getUseColoredFileIconsFlag("", "")) {
            if (mergedInfo.getArchiveInfo() == null) {
                return workfileIcons[0];
            } else {
                javax.swing.ImageIcon imageIcon = fileIcons[0];
                switch (mergedInfo.getStatusIndex()) {
                    case MergedInfoInterface.CURRENT_STATUS_INDEX:
                        imageIcon = fileIcons[1];
                        break;
                    case MergedInfoInterface.DIFFERENT_STATUS_INDEX:
                    case MergedInfoInterface.MERGE_REQUIRED_STATUS_INDEX:
                    case MergedInfoInterface.STALE_STATUS_INDEX:
                    case MergedInfoInterface.MISSING_STATUS_INDEX:
                        imageIcon = fileIcons[2];
                        break;
                    case MergedInfoInterface.YOUR_COPY_CHANGED_STATUS_INDEX:
                        // <editor-fold>  TODO
                        imageIcon = fileIcons[3];
                        // </editor-fold>
                        break;
                    default:
                        break;
                }
                return imageIcon;
            }
        } else {
            if (mergedInfo.getArchiveInfo() == null) {
                return workfileIcons[0];
            } else {
                return fileIcons[0];
            }
        }
    }

    @Override
    public void setDirectoryManagers(final DirectoryManagerInterface[] managers, final boolean showProgressFlag, final boolean columnHeaderClickedFlag) {
        // Don't bother to do anything here while there is stuff in-progress.
        if (ClientTransactionManager.getInstance().getOpenTransactionCount() > 0) {
            warnProblem("skip 267");
            return;
        }
        if (workerThreadCounter.get() > 0) {
            warnProblem("skip 271");
            return;
        } else {
            workerThreadCounter.getAndIncrement();
            warnProblem("execute 275");
        }

        // Make sure we are not listeners to the old directory managers
        if (getDirectoryManagers() != null) {
            for (DirectoryManagerInterface m_DirectoryManager : getDirectoryManagers()) {
                if (m_DirectoryManager != null) {
                    m_DirectoryManager.removeChangeListener(this);
                }
            }
        }
        final FileTableModel finalThis = this;

        // Maybe display the progress dialog.
        ParentChildProgressDialog progressDialog = null;
        if (showProgressFlag) {
            progressDialog = OperationBaseClass.createParentProgressDialog("Updating file information...", 10);
            progressDialog.setAutoClose(false);
        }
        final ParentChildProgressDialog progressMonitor = progressDialog;
        final String fServerName = QWinFrame.getQWinFrame().getServerName();
        int transactionID = 0;

        // Show busy
        transactionID = ClientTransactionManager.getInstance().beginTransaction(fServerName);
        final int fTransactionID = transactionID;

        Runnable worker = () -> {
            try {
                // Create a TreeMap that is sorted in the current sort order.
                sortedMap = Collections.synchronizedMap(new TreeMap<>());

                if (managers != null) {
                    if (showProgressFlag && progressMonitor != null) {
                        // Run this on the Swing thread.
                        Runnable fireChange = () -> {
                            progressMonitor.initParentProgressBar(0, managers.length);
                        };
                        SwingUtilities.invokeLater(fireChange);
                    }

                    for (int i = 0; i < managers.length; i++) {
                        if (showProgressFlag && (progressMonitor != null) && progressMonitor.getIsCancelled()) {
                            break;
                        }

                        DirectoryManagerInterface manager = managers[i];
                        synchronized (manager) {
                            manager.setHasChanged(false);

                            // Get the collection of merged info.
                            Collection collection = manager.getMergedInfoCollection();

                            // If there is anything in the collection yet... (at initialization
                            // the collection may not exist yet...).
                            if (collection != null) {
                                int max = collection.size();
                                int count = 0;
                                if (showProgressFlag) {
                                    OperationBaseClass.updateParentChildProgressDialog(i, "Updating directory: " + manager.getAppendedPath(), progressMonitor);
                                    OperationBaseClass.initProgressDialog("Updating: " + manager.getAppendedPath(), 0, max, progressMonitor);
                                }

                                Iterator it = collection.iterator();
                                while (it.hasNext()) {
                                    MergedInfoInterface mergedInfo = (MergedInfoInterface) it.next();
                                    if (passesFileFilters(mergedInfo)) {
                                        sortedMap.put(getSortKey(mergedInfo), mergedInfo);
                                    }
                                    if (showProgressFlag) {
                                        OperationBaseClass.updateProgressDialog(count++, "Updating information for: " + mergedInfo.getShortWorkfileName(), progressMonitor);
                                    }
                                }
                            }

                            manager.addChangeListener(finalThis);
                        }
                    }
                }
            } catch (Exception e) {
                warnProblem("Caught exception when updating file information: " + e.getClass().toString() + ": " + e.getLocalizedMessage());
                warnProblem(Utility.expandStackTraceToString(e));
            } finally {
                synchronized (finalThis) {
                    setDirectoryManagers(managers);

                    // And put this in the array we associate with the screen display
                    arrayList = new ArrayList<>(sortedMap.values());

                    // Other threads can now proceed.
                    finalThis.notifyAll();

                    // Run the update on the Swing thread.
                    Runnable fireChange = () -> {
                        QWinFrame.getQWinFrame().getStatusBar().updateStatusInfo();
                        if (showProgressFlag && progressMonitor != null) {
                            progressMonitor.close();
                        }
                        ClientTransactionManager.getInstance().endTransaction(fServerName, fTransactionID);
                        fireTableChanged(new javax.swing.event.TableModelEvent(FileTableModel.this));
                    };
                    SwingUtilities.invokeLater(fireChange);
                }
                workerThreadCounter.getAndDecrement();
            }
        };

        // Wait for the bulk of the work to get done here
        synchronized (finalThis) {
            try {
                // Put all this on a separate worker thread.
                QWinFrame.getQWinFrame().getWorkerThreadPool().execute(worker);
                finalThis.wait();
            } catch (InterruptedException e) {
                warnProblem("Caught Interrupted exception waiting on setDirectoryManagers worker thread: " + e.getLocalizedMessage());
                // Restore interrupted state...
                Thread.currentThread().interrupt();
            }
        }
    }

    private Comparable getSortKey(MergedInfoInterface mergedInfo) {
        int column = getSortColumnInteger();
        String appendedPath = mergedInfo.getArchiveDirManager().getAppendedPath();
        String sortKey = mergedInfo.getMergedInfoKey() + appendedPath;

        switch (column) {
            case FILE_STATUS_COLUMN_INDEX:
                sortKey = mergedInfo.getStatusValue() + mergedInfo.getMergedInfoKey() + appendedPath;
                break;
            case LASTCHECKIN_COLUMN_INDEX:
                sortKey = Long.toString(Long.MAX_VALUE - mergedInfo.getLastCheckInDate().getTime()) + mergedInfo.getMergedInfoKey() + appendedPath;
                break;
            case FILESIZE_COLUMN_INDEX:
                // Need to sort by filename also, since the workfile size may
                // be an empty string.
                String sizeString;
                if (mergedInfo.getWorkfile() == null) {
                    sizeString = "";
                } else {
                    long sortableSize = Long.MAX_VALUE - mergedInfo.getWorkfileSize();
                    sizeString = longFormatter.format(sortableSize);
                }
                sortKey = sizeString + mergedInfo.getMergedInfoKey() + appendedPath;
                break;
            case LASTEDITBY_COLUMN_INDEX:
                sortKey = mergedInfo.getLastEditBy() + mergedInfo.getMergedInfoKey() + appendedPath;
                break;
            case APPENDED_PATH_INDEX:
                sortKey = appendedPath + "/" + mergedInfo.getMergedInfoKey();
                break;
            case FILE_LABELS_INDEX:
                String labelPrefix = "";
                String labels = formatLabelColumn(mergedInfo);
                if (!labels.isEmpty()) {
                    labelPrefix = "0000000" + labels;
                }
                sortKey = labelPrefix + mergedInfo.getMergedInfoKey() + appendedPath;
                break;
            default:
            case FILENAME_COLUMN_INDEX:
                break;
        }
        return new AscendDecendSortKey(sortKey, getAscendingSortFlag());
    }

    private String formatLabelColumn(MergedInfoInterface mergedInfo) {
        String columnText = "";
        CommonLabel commonLabel = QVCSConstants.getCommonLabel();
        if ((mergedInfo.getLabelList() != null) && (commonLabel == null)) {
            if (!mergedInfo.getLabelList().isEmpty()) {
                List<String> labelList = mergedInfo.getLabelList();
                StringBuilder assembleLabels = new StringBuilder();
                for (String label : labelList) {
                    assembleLabels.append(label).append(" ");
                }
                columnText = assembleLabels.toString();
            }
        } else {
            if (commonLabel != null) {
                columnText = commonLabel.getLabelText();
            }
        }
        return columnText;
    }
}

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
package com.qumasoft.guitools.qwin.dialog;

import com.qumasoft.guitools.qwin.QWinFrame;
import com.qumasoft.qvcslib.Utility;
import java.awt.Font;
import java.io.File;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFileChooser;

/**
 * Get view utility command dialog. Used to define what utility to use for viewing files with a given file extension.
 * @author Jim Voris
 */
public class GetViewUtilityCommandDialog extends AbstractQWinCommandDialog {
    private static final long serialVersionUID = -4521896383884385457L;

    private String selectedUtility;
    private boolean isOKFlag;
    private boolean useForFilesOfThisExtensionFlag;
    private final DefaultComboBoxModel<String> utilityComboModel;

    /**
     * Create a new get view utility command dialog.
     * @param parent the parent frame.
     * @param modal is this modal.
     * @param existingCommands the list of existing commands.
     */
    public GetViewUtilityCommandDialog(java.awt.Frame parent, boolean modal, String[] existingCommands) {
        super(parent, modal);
        initComponents();
        getRootPane().setDefaultButton(okButton);
        utilityComboModel = new DefaultComboBoxModel<>(existingCommands);
        viewUtilityComboBox.setModel(utilityComboModel);

        // If there is anything in the combo, select the first element.
        if (existingCommands.length > 0) {
            utilityComboModel.setSelectedItem(utilityComboModel.getElementAt(0));
            selectedUtility = (String) viewUtilityComboBox.getModel().getSelectedItem();
        }
        setFont();
        center();
    }

    /**
     * This method is called from within the constructor to initialize the form. WARNING: Do NOT modify this code. The content of this method is always regenerated
     * by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        parentPanel = new javax.swing.JPanel();
        innerParentPanel = new javax.swing.JPanel();
        viewUtilityPanel = new javax.swing.JPanel();
        viewUtilityLabel = new javax.swing.JLabel();
        utilityLocationPanel = new javax.swing.JPanel();
        viewUtilityComboBox = new javax.swing.JComboBox();
        browseButton = new javax.swing.JButton();
        useForThisExtensionCheckBox = new javax.swing.JCheckBox();
        okCancelButtonPanel = new javax.swing.JPanel();
        okButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();
        topSpacerPanel = new javax.swing.JPanel();
        leftSpacerPanel = new javax.swing.JPanel();
        rightSpacerPanel = new javax.swing.JPanel();
        bottomSpacerPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Choose View Utility");
        setMinimumSize(new java.awt.Dimension(700, 300));
        setPreferredSize(new java.awt.Dimension(1174, 300));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                closeDialog(evt);
            }
        });

        parentPanel.setLayout(new java.awt.BorderLayout());

        innerParentPanel.setLayout(new java.awt.GridLayout(2, 0, 0, 2));

        viewUtilityPanel.setLayout(new java.awt.BorderLayout());

        viewUtilityLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        viewUtilityLabel.setLabelFor(viewUtilityComboBox);
        viewUtilityLabel.setText("Choose the program to use for viewing this file.");
        viewUtilityPanel.add(viewUtilityLabel, java.awt.BorderLayout.NORTH);

        utilityLocationPanel.setMaximumSize(new java.awt.Dimension(32907, 40));
        utilityLocationPanel.setMinimumSize(new java.awt.Dimension(375, 40));
        utilityLocationPanel.setPreferredSize(new java.awt.Dimension(375, 40));
        utilityLocationPanel.setLayout(new java.awt.BorderLayout());

        viewUtilityComboBox.setEditable(true);
        viewUtilityComboBox.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        viewUtilityComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewUtilityComboBoxActionPerformed(evt);
            }
        });
        utilityLocationPanel.add(viewUtilityComboBox, java.awt.BorderLayout.CENTER);

        browseButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        browseButton.setText("Browse...");
        browseButton.setMaximumSize(new java.awt.Dimension(180, 35));
        browseButton.setMinimumSize(new java.awt.Dimension(180, 35));
        browseButton.setPreferredSize(new java.awt.Dimension(180, 35));
        browseButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                browseButtonActionPerformed(evt);
            }
        });
        utilityLocationPanel.add(browseButton, java.awt.BorderLayout.EAST);

        viewUtilityPanel.add(utilityLocationPanel, java.awt.BorderLayout.CENTER);

        innerParentPanel.add(viewUtilityPanel);

        useForThisExtensionCheckBox.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        useForThisExtensionCheckBox.setText("Always use the selected program to open this kind of file.");
        innerParentPanel.add(useForThisExtensionCheckBox);

        parentPanel.add(innerParentPanel, java.awt.BorderLayout.PAGE_START);

        okButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        okButton.setText("   OK   ");
        okButton.setMaximumSize(new java.awt.Dimension(120, 35));
        okButton.setMinimumSize(new java.awt.Dimension(120, 35));
        okButton.setPreferredSize(new java.awt.Dimension(120, 35));
        okButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                okButtonActionPerformed(evt);
            }
        });
        okCancelButtonPanel.add(okButton);

        cancelButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        cancelButton.setText("Cancel");
        cancelButton.setMaximumSize(new java.awt.Dimension(120, 35));
        cancelButton.setMinimumSize(new java.awt.Dimension(120, 35));
        cancelButton.setPreferredSize(new java.awt.Dimension(120, 35));
        cancelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });
        okCancelButtonPanel.add(cancelButton);

        parentPanel.add(okCancelButtonPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(parentPanel, java.awt.BorderLayout.CENTER);

        topSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout topSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(topSpacerPanel);
        topSpacerPanel.setLayout(topSpacerPanelLayout);
        topSpacerPanelLayout.setHorizontalGroup(
            topSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 1174, Short.MAX_VALUE)
        );
        topSpacerPanelLayout.setVerticalGroup(
            topSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(topSpacerPanel, java.awt.BorderLayout.NORTH);

        leftSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout leftSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(leftSpacerPanel);
        leftSpacerPanel.setLayout(leftSpacerPanelLayout);
        leftSpacerPanelLayout.setHorizontalGroup(
            leftSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );
        leftSpacerPanelLayout.setVerticalGroup(
            leftSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 161, Short.MAX_VALUE)
        );

        getContentPane().add(leftSpacerPanel, java.awt.BorderLayout.WEST);

        rightSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout rightSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(rightSpacerPanel);
        rightSpacerPanel.setLayout(rightSpacerPanelLayout);
        rightSpacerPanelLayout.setHorizontalGroup(
            rightSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );
        rightSpacerPanelLayout.setVerticalGroup(
            rightSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 161, Short.MAX_VALUE)
        );

        getContentPane().add(rightSpacerPanel, java.awt.BorderLayout.EAST);

        bottomSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout bottomSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(bottomSpacerPanel);
        bottomSpacerPanel.setLayout(bottomSpacerPanelLayout);
        bottomSpacerPanelLayout.setHorizontalGroup(
            bottomSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 1174, Short.MAX_VALUE)
        );
        bottomSpacerPanelLayout.setVerticalGroup(
            bottomSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(bottomSpacerPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void viewUtilityComboBoxActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_viewUtilityComboBoxActionPerformed
    {//GEN-HEADEREND:event_viewUtilityComboBoxActionPerformed
        selectedUtility = (String) viewUtilityComboBox.getModel().getSelectedItem();
    }//GEN-LAST:event_viewUtilityComboBoxActionPerformed

    private void closeDialog(java.awt.event.WindowEvent evt)//GEN-FIRST:event_closeDialog
    {//GEN-HEADEREND:event_closeDialog
        setVisible(false);
        dispose();
    }//GEN-LAST:event_closeDialog

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_cancelButtonActionPerformed
    {//GEN-HEADEREND:event_cancelButtonActionPerformed
        closeDialog(null);
    }//GEN-LAST:event_cancelButtonActionPerformed

    private void okButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_okButtonActionPerformed
    {//GEN-HEADEREND:event_okButtonActionPerformed
        isOKFlag = true;
        useForFilesOfThisExtensionFlag = getUseForFilesOfThisTypeFlag();
        closeDialog(null);
    }//GEN-LAST:event_okButtonActionPerformed

    private void browseButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_browseButtonActionPerformed
    {//GEN-HEADEREND:event_browseButtonActionPerformed
        String viewUtility = selectUtility("Select the utility for viewing this file");
        if (viewUtility.length() > 0) {
            this.selectedUtility = viewUtility;
            utilityComboModel.addElement(viewUtility);
            utilityComboModel.setSelectedItem(viewUtility);
        }
    }//GEN-LAST:event_browseButtonActionPerformed

    @Override
    public void dismissDialog() {
        cancelButtonActionPerformed(null);
    }

    public boolean getUseForFilesOfThisExtensionFlag() {
        return useForFilesOfThisExtensionFlag;
    }

    public boolean getIsOK() {
        return isOKFlag;
    }

    private boolean getUseForFilesOfThisTypeFlag() {
        boolean retVal = false;
        Object flag = useForThisExtensionCheckBox.getSelectedObjects();
        if (flag != null) {
            retVal = true;
        }
        return retVal;
    }

    private String selectUtility(String dialogTitle) {
        String viewUtility;
        String initialDirectory = System.getProperty("user.dir");
        int fontSize = QWinFrame.getQWinFrame().getFontSize() + 1;
        Font font = QWinFrame.getQWinFrame().getFont(fontSize);
        JFileChooser chooser = new JFileChooser();
        UtilityFileFilter filter = new UtilityFileFilter();
        chooser.setFileFilter(filter);
        chooser.setDialogTitle(dialogTitle);
        chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        chooser.setApproveButtonText("Select");
        setFileChooserFont(chooser, font);
        if (initialDirectory.length() > 0) {
            chooser.setCurrentDirectory(new File(initialDirectory));
        }
        int returnVal = chooser.showOpenDialog(this);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            viewUtility = chooser.getSelectedFile().getAbsolutePath();
            if (Utility.isMacintosh()) {
                viewUtility = adjustUtilityPath(viewUtility);
            }
        } else {
            viewUtility = "";
        }
        return viewUtility;
    }

    public String getSelectedUtility() {
        return selectedUtility;
    }

    private String adjustUtilityPath(String viewUtility) {
        String returnViewUtility = viewUtility;
        if (viewUtility.endsWith(".app")) {
            int endIndex = viewUtility.lastIndexOf('.');
            int startIndex = 1 + viewUtility.lastIndexOf('/');
            String shortUtilityName = viewUtility.substring(startIndex, endIndex);
            returnViewUtility = viewUtility + "/Contents/MacOS/" + shortUtilityName;
        }
        return returnViewUtility;
    }

    static class UtilityFileFilter extends javax.swing.filechooser.FileFilter {

        @Override
        public boolean accept(java.io.File file) {
            return file.isFile() || file.isDirectory();
        }

        @Override
        public String getDescription() {
            return "Show all files";
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bottomSpacerPanel;
    private javax.swing.JButton browseButton;
    private javax.swing.JButton cancelButton;
    private javax.swing.JPanel innerParentPanel;
    private javax.swing.JPanel leftSpacerPanel;
    private javax.swing.JButton okButton;
    private javax.swing.JPanel okCancelButtonPanel;
    private javax.swing.JPanel parentPanel;
    private javax.swing.JPanel rightSpacerPanel;
    private javax.swing.JPanel topSpacerPanel;
    private javax.swing.JCheckBox useForThisExtensionCheckBox;
    private javax.swing.JPanel utilityLocationPanel;
    private javax.swing.JComboBox viewUtilityComboBox;
    private javax.swing.JLabel viewUtilityLabel;
    private javax.swing.JPanel viewUtilityPanel;
    // End of variables declaration//GEN-END:variables
}

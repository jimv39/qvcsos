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

import com.qumasoft.guitools.qwin.BranchComboModel;
import com.qumasoft.guitools.qwin.BranchTreeNode;
import com.qumasoft.guitools.qwin.QWinFrame;
import com.qumasoft.guitools.qwin.ReadOnlyBranchNode;
import com.qumasoft.guitools.qwin.ReadOnlyMoveableTagBranchNode;
import com.qumasoft.guitools.qwin.ReadWriteBranchNode;
import com.qumasoft.guitools.qwin.ReleaseBranchNode;
import com.qumasoft.guitools.qwin.TagComboModel;
import com.qumasoft.qvcslib.QVCSConstants;
import com.qumasoft.qvcslib.QVCSException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Maintain branch properties dialog.
 * @author Jim Voris
 */
public class MaintainBranchPropertiesDialog extends AbstractQWinCommandDialog {
    private static final long serialVersionUID = -906025674426107443L;

    private boolean isOKFlag;
    private String branchName;
    private boolean isTrunkFlag;
    private boolean isTagBasedBranchFlag;
    private boolean isTagBasedMoveableBranchFlag;
    private boolean isFeatureBranchFlag;
    private boolean isReleaseBranchFlag;
    private String tagString;
    private String parentBranchName;
    private final BranchComboModel branchComboModel;
    private final TagComboModel tagComboModel;
    private static final String TRUNK_BRANCH_DESCRIPTION
            = "The Trunk branch is the default branch. You can perform checkins on this branch, and create child branches.";
    private static final String READ_ONLY_TAG_BASED_BRANCH_DESCRIPTION =
            "A read only tag based branch requires you to choose a tag that serves as the basis for the branch.  "
            + "The basis branch will be the current branch. You are not allowed to "
            + "perform any checkins on this new branch. It is read-only. "
            + "This branch type is a way to see what this parent branch looked like at the time the branch tag was created.";
    private static final String READ_ONLY_MOVEABLE_TAG_BASED_BRANCH_DESCRIPTION =
            "A read only moveable tag based branch requires you to choose a moveable tag that serves as the basis for the branch.  "
            + "The basis branch will be the current branch. You are not allowed to "
            + "perform any checkins on this new branch. It is read-only. "
            + "This branch type is a way to see what this parent branch looked like at the commit time associsated with the moveable tag.";
    private static final String FEATURE_BRANCH_DESCRIPTION =
            "A feature branch allows checkins made on the feature branch's parent to flow through to the feature branch.  "
            + "This approach makes it a good alternative for working on adding features, since changes "
            + "on the parent are immediately visible on the feature branch. When you are satisfied that your work for "
            + "the feature is complete, you can promote your changes back to the parent branch (typically the Trunk).  "
            + "The current branch will serve as the parent of this branch.";
    private static final String RELEASE_BRANCH_DESCRIPTION
            = "On a release branch, checkins made on the branch's parent do not flow through to the branch.  "
            + "This approach makes sense when creating a patch release, or when creating a branch that will serve as the "
            + "anchor for a release. The current branch will serve as the parent of this branch.  Typically, "
            + "this is the Trunk. A release branch is NOT allowed to have child branches.";

    /**
     * Creates new form MaintainBranchPropertiesDialog.
     *
     * @param parent the parent frame window.
     * @param pBranchName the parent branch name.
     * @param tagList the list of tags for the current project/branch.
     * @param modal flag to indicate that dialog is modal.
     */
    public MaintainBranchPropertiesDialog(java.awt.Frame parent, String pBranchName, List<String> tagList, boolean modal) {
        super(parent, modal);
        this.branchComboModel = new BranchComboModel();
        // Remove the Trunk...
        branchComboModel.removeElementAt(0);

        this.tagComboModel = new TagComboModel(tagList);
        this.parentBranchName = pBranchName;

        initComponents();
        getRootPane().setDefaultButton(okButton);

        branchComboModel.setSelectedItem(BranchComboModel.FEATURE_BRANCH);
        branchTypeComboBox.setModel(branchComboModel);
        describeBranchTextArea.setText(FEATURE_BRANCH_DESCRIPTION);

        populateComponents();

        setFont();
        center();
        branchTypeComboBoxActionPerformed(null);
    }

    /**
     * Creates new form MaintainBranchPropertiesDialog. This constructor is used
     * to display the properties of an existing branch.
     *
     * @param parent the parent frame window.
     * @param tagList the list of tags for the current project/branch.
     * @param modal flag to indicate whether dialog should be modal.
     * @param branchNode the branch node.
     */
    public MaintainBranchPropertiesDialog(java.awt.Frame parent, List<String> tagList, boolean modal, BranchTreeNode branchNode) {
        super(parent, modal);
        branchName = branchNode.getBranchName();

        this.branchComboModel = new BranchComboModel();
        this.branchComboModel.removeAllElements();
        this.tagComboModel = new TagComboModel(tagList);
        String tag = "";

        if (branchNode instanceof ReadOnlyMoveableTagBranchNode) {
            isTagBasedBranchFlag = true;
            isTagBasedMoveableBranchFlag = true;
            ReadOnlyMoveableTagBranchNode bn = (ReadOnlyMoveableTagBranchNode) branchNode;
            tag = bn.getTagString();
            parentBranchName = bn.getParentBranchName();
        }
        if (branchNode instanceof ReadOnlyBranchNode) {
            isTagBasedBranchFlag = true;
            isTagBasedMoveableBranchFlag = false;
            ReadOnlyBranchNode bn = (ReadOnlyBranchNode) branchNode;
            tag = bn.getTagString();
            parentBranchName = bn.getParentBranchName();
        }
        if (branchNode instanceof ReleaseBranchNode) {
            isReleaseBranchFlag = true;
            ReleaseBranchNode bn = (ReleaseBranchNode) branchNode;
            parentBranchName = bn.getParentBranchName();
        }
        if (branchNode instanceof ReadWriteBranchNode) {
            isFeatureBranchFlag = true;
            if (0 == branchName.compareTo(QVCSConstants.QVCS_TRUNK_BRANCH)) {
                isTrunkFlag = true;
            } else {
                isTrunkFlag = false;
            }
            ReadWriteBranchNode bn = (ReadWriteBranchNode) branchNode;
            parentBranchName = bn.getParentBranchName();
        }

        initComponents();
        branchTypeComboBox.setModel(branchComboModel);
        populateComponents();

        if (isTagBasedBranchFlag) {
            this.tagComboModel.addElement(tag);
            chooseTagComboBox.setSelectedItem(tag);
            if (isTagBasedMoveableBranchFlag) {
                chooseTagLabel.setText("Tag for this moveable tag based branch:");
            } else {
                chooseTagLabel.setText("Tag for this tag based branch:");
            }
            this.branchComboModel.addElement(BranchComboModel.READ_ONLY_TAG_BASED_BRANCH);
            branchTypeComboBox.setSelectedItem(BranchComboModel.READ_ONLY_TAG_BASED_BRANCH);
        } else if (isFeatureBranchFlag) {
            isTagBasedBranchFlag = false;
            this.branchComboModel.addElement(BranchComboModel.FEATURE_BRANCH);
            branchTypeComboBox.setSelectedItem(BranchComboModel.FEATURE_BRANCH);
        } else if (isReleaseBranchFlag) {
            isTagBasedBranchFlag = false;
            this.branchComboModel.addElement(BranchComboModel.RELEASE_BRANCH);
            branchTypeComboBox.setSelectedItem(BranchComboModel.RELEASE_BRANCH);
        } else {
            isTagBasedBranchFlag = false;
            this.branchComboModel.addElement(BranchComboModel.TRUNK_BRANCH);
            branchTypeComboBox.setSelectedItem(BranchComboModel.TRUNK_BRANCH);
        }

        // They can look, but cannot change anything.
        branchNameTextField.setEditable(false);
        chooseTagComboBox.setEnabled(false);

        okButton.setEnabled(false);
        branchNameLabel.setText("Branch Name:");
        cancelButton.setText("Close");

        branchTypeComboBoxActionPerformed(null);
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
        innerNorthPanel = new javax.swing.JPanel();
        branchNamePanel = new javax.swing.JPanel();
        branchNameTextField = new javax.swing.JTextField();
        branchNameLabel = new javax.swing.JLabel();
        branchTypePanel = new javax.swing.JPanel();
        branchTypeLabel = new javax.swing.JLabel();
        branchTypeComboBox = new javax.swing.JComboBox();
        describeBranchTextArea = new javax.swing.JTextArea();
        innerSouthPanel = new javax.swing.JPanel();
        chooseTagPanel = new javax.swing.JPanel();
        chooseTagLabel = new javax.swing.JLabel();
        chooseTagComboBox = new javax.swing.JComboBox<>();
        parentBranchPanel = new javax.swing.JPanel();
        parentBranchLabel = new javax.swing.JLabel();
        parentBranchTextField = new javax.swing.JTextField();
        okCancelButtonPanel = new javax.swing.JPanel();
        okButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();
        topSpacerPanel = new javax.swing.JPanel();
        leftSpacerPanel = new javax.swing.JPanel();
        rightSpacerPanel = new javax.swing.JPanel();
        bottomSpacerPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Branch Properties");
        setMinimumSize(new java.awt.Dimension(700, 600));
        setName("MaintainBranchPropertiesDialog"); // NOI18N
        setPreferredSize(new java.awt.Dimension(700, 600));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                closeDialog(evt);
            }
        });

        parentPanel.setLayout(new java.awt.BorderLayout());

        innerParentPanel.setLayout(new java.awt.BorderLayout());

        innerNorthPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 3));

        branchNamePanel.setLayout(new java.awt.BorderLayout());

        branchNameTextField.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        branchNameTextField.setToolTipText("Enter branch name");
        branchNamePanel.add(branchNameTextField, java.awt.BorderLayout.SOUTH);

        branchNameLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        branchNameLabel.setText("Define Branch Name:");
        branchNameLabel.setToolTipText("");
        branchNamePanel.add(branchNameLabel, java.awt.BorderLayout.NORTH);

        innerNorthPanel.add(branchNamePanel);

        branchTypePanel.setMaximumSize(new java.awt.Dimension(2147483647, 50));
        branchTypePanel.setMinimumSize(new java.awt.Dimension(300, 50));
        branchTypePanel.setPreferredSize(new java.awt.Dimension(300, 50));
        branchTypePanel.setLayout(new java.awt.BorderLayout());

        branchTypeLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        branchTypeLabel.setText("Choose Branch Type:");
        branchTypePanel.add(branchTypeLabel, java.awt.BorderLayout.NORTH);

        branchTypeComboBox.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        branchTypeComboBox.setToolTipText("Choose the type of branch.");
        branchTypeComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                branchTypeComboBoxActionPerformed(evt);
            }
        });
        branchTypePanel.add(branchTypeComboBox, java.awt.BorderLayout.SOUTH);

        innerNorthPanel.add(branchTypePanel);

        innerParentPanel.add(innerNorthPanel, java.awt.BorderLayout.NORTH);

        describeBranchTextArea.setEditable(false);
        describeBranchTextArea.setBackground(javax.swing.UIManager.getDefaults().getColor("InternalFrame.background"));
        describeBranchTextArea.setColumns(20);
        describeBranchTextArea.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        describeBranchTextArea.setLineWrap(true);
        describeBranchTextArea.setRows(5);
        describeBranchTextArea.setTabSize(4);
        describeBranchTextArea.setWrapStyleWord(true);
        describeBranchTextArea.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        innerParentPanel.add(describeBranchTextArea, java.awt.BorderLayout.CENTER);

        innerSouthPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 3));

        chooseTagPanel.setLayout(new java.awt.BorderLayout());

        chooseTagLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        chooseTagLabel.setText("Choose tag for this tag based branch:");
        chooseTagLabel.setEnabled(false);
        chooseTagPanel.add(chooseTagLabel, java.awt.BorderLayout.NORTH);

        chooseTagComboBox.setFont(new java.awt.Font("Ubuntu", 0, 12)); // NOI18N
        chooseTagComboBox.setModel(this.tagComboModel);
        chooseTagComboBox.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                chooseTagComboBoxItemStateChanged(evt);
            }
        });
        chooseTagComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseTagComboBoxActionPerformed(evt);
            }
        });
        chooseTagPanel.add(chooseTagComboBox, java.awt.BorderLayout.SOUTH);

        innerSouthPanel.add(chooseTagPanel);

        parentBranchPanel.setLayout(new java.awt.BorderLayout());

        parentBranchLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        parentBranchLabel.setText("Parent branch:");
        parentBranchPanel.add(parentBranchLabel, java.awt.BorderLayout.NORTH);

        parentBranchTextField.setEditable(false);
        parentBranchTextField.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        parentBranchPanel.add(parentBranchTextField, java.awt.BorderLayout.SOUTH);

        innerSouthPanel.add(parentBranchPanel);

        innerParentPanel.add(innerSouthPanel, java.awt.BorderLayout.SOUTH);

        parentPanel.add(innerParentPanel, java.awt.BorderLayout.CENTER);

        okButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        okButton.setText("   OK   ");
        okButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                okButtonActionPerformed(evt);
            }
        });
        okCancelButtonPanel.add(okButton);

        cancelButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        cancelButton.setText("Cancel");
        cancelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });
        okCancelButtonPanel.add(cancelButton);

        parentPanel.add(okCancelButtonPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(parentPanel, java.awt.BorderLayout.CENTER);

        topSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));
        topSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        topSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout topSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(topSpacerPanel);
        topSpacerPanel.setLayout(topSpacerPanelLayout);
        topSpacerPanelLayout.setHorizontalGroup(
            topSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 4306, Short.MAX_VALUE)
        );
        topSpacerPanelLayout.setVerticalGroup(
            topSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(topSpacerPanel, java.awt.BorderLayout.NORTH);

        leftSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));
        leftSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        leftSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout leftSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(leftSpacerPanel);
        leftSpacerPanel.setLayout(leftSpacerPanelLayout);
        leftSpacerPanelLayout.setHorizontalGroup(
            leftSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );
        leftSpacerPanelLayout.setVerticalGroup(
            leftSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 476, Short.MAX_VALUE)
        );

        getContentPane().add(leftSpacerPanel, java.awt.BorderLayout.WEST);

        rightSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));
        rightSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        rightSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout rightSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(rightSpacerPanel);
        rightSpacerPanel.setLayout(rightSpacerPanelLayout);
        rightSpacerPanelLayout.setHorizontalGroup(
            rightSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );
        rightSpacerPanelLayout.setVerticalGroup(
            rightSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 476, Short.MAX_VALUE)
        );

        getContentPane().add(rightSpacerPanel, java.awt.BorderLayout.EAST);

        bottomSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));
        bottomSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        bottomSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout bottomSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(bottomSpacerPanel);
        bottomSpacerPanel.setLayout(bottomSpacerPanelLayout);
        bottomSpacerPanelLayout.setHorizontalGroup(
            bottomSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 4306, Short.MAX_VALUE)
        );
        bottomSpacerPanelLayout.setVerticalGroup(
            bottomSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(bottomSpacerPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void closeDialog(java.awt.event.WindowEvent evt)//GEN-FIRST:event_closeDialog
    {//GEN-HEADEREND:event_closeDialog
        setVisible(false);
        dispose();
    }//GEN-LAST:event_closeDialog

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_cancelButtonActionPerformed
    {//GEN-HEADEREND:event_cancelButtonActionPerformed
        isOKFlag = false;
        closeDialog(null);
    }//GEN-LAST:event_cancelButtonActionPerformed

    private void okButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_okButtonActionPerformed
    {//GEN-HEADEREND:event_okButtonActionPerformed
        try {
            validateUserData();
            isOKFlag = true;
            closeDialog(null);
        } catch (final QVCSException e) {
            // Run the update on the Swing thread.
            Runnable later = new Runnable() {

                @Override
                public void run() {
                    // Let the user know that there was a problem.
                    JOptionPane.showMessageDialog(QWinFrame.getQWinFrame(), e.getLocalizedMessage(), "Invalid Choices", JOptionPane.WARNING_MESSAGE);
                }
            };
            SwingUtilities.invokeLater(later);
        }
    }//GEN-LAST:event_okButtonActionPerformed

private void branchTypeComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_branchTypeComboBoxActionPerformed
    // Display different text in the text area to describe the selected branch type.
    String selectedBranch = (String) branchTypeComboBox.getSelectedItem();
    int selectedBranchType = branchComboModel.getBranchType(selectedBranch);
    clearFlags();

    switch (selectedBranchType) {
        case BranchComboModel.READ_ONLY_TAG_BASED_BRANCH_TYPE: {
            if (isTagBasedMoveableBranchFlag) {
                describeBranchTextArea.setText(READ_ONLY_MOVEABLE_TAG_BASED_BRANCH_DESCRIPTION);
            } else {
                describeBranchTextArea.setText(READ_ONLY_TAG_BASED_BRANCH_DESCRIPTION);
            }
            isTagBasedBranchFlag = true;
            enableFeatureBranchControls(false);
            enableReleaseBranchControls(false);
            enableReadOnlyTagBasedBranchControls(true);
            break;
        }
        case BranchComboModel.FEATURE_BRANCH_TYPE: {
            if (isTrunkFlag) {
                describeBranchTextArea.setText(TRUNK_BRANCH_DESCRIPTION);
            } else {
                describeBranchTextArea.setText(FEATURE_BRANCH_DESCRIPTION);
            }
            isFeatureBranchFlag = true;
            enableReadOnlyTagBasedBranchControls(false);
            enableReleaseBranchControls(false);
            enableFeatureBranchControls(true);
            break;
        }
        case BranchComboModel.RELEASE_BRANCH_TYPE: {
            describeBranchTextArea.setText(RELEASE_BRANCH_DESCRIPTION);
            isReleaseBranchFlag = true;
            enableReadOnlyTagBasedBranchControls(false);
            enableFeatureBranchControls(false);
            enableReleaseBranchControls(true);
            break;
        }
        default: {
            describeBranchTextArea.setText(TRUNK_BRANCH_DESCRIPTION);
            enableReadOnlyTagBasedBranchControls(false);
            enableReleaseBranchControls(false);
            enableFeatureBranchControls(true);
            break;
        }
    }
}//GEN-LAST:event_branchTypeComboBoxActionPerformed

    private void chooseTagComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chooseTagComboBoxActionPerformed
        // Get the tag string.
        String selectedTag = (String) chooseTagComboBox.getSelectedItem();
        this.tagString = selectedTag;
    }//GEN-LAST:event_chooseTagComboBoxActionPerformed

    private void chooseTagComboBoxItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_chooseTagComboBoxItemStateChanged
        chooseTagComboBoxActionPerformed(null);
    }//GEN-LAST:event_chooseTagComboBoxItemStateChanged

    private void enableReadOnlyTagBasedBranchControls(boolean flag) {
        chooseTagLabel.setEnabled(flag);
        chooseTagComboBox.setEnabled(flag);
    }

    private void enableFeatureBranchControls(boolean flag) {
    }

    private void enableReleaseBranchControls(boolean flag) {
    }

    @Override
    public void dismissDialog() {
        cancelButtonActionPerformed(null);
    }

    public boolean getIsOK() {
        return isOKFlag;
    }

    private void populateComponents() {
        branchNameTextField.setText(branchName);
        parentBranchTextField.setText(parentBranchName);
    }

    private void clearFlags() {
        isTagBasedBranchFlag = false;
        isFeatureBranchFlag = false;
        isReleaseBranchFlag = false;
    }

    public boolean getIsTagBasedBranchFlag() {
        return isTagBasedBranchFlag;
    }

    public boolean getIsFeatureBranchFlag() {
        return isFeatureBranchFlag;
    }

    public boolean getIsReleaseBranchFlag() {
        return isReleaseBranchFlag;
    }

    public String getParentBranchName() {
        return parentBranchName;
    }

    public String getBranchName() {
        return branchName;
    }

    public String getTag() {
        return tagString;
    }

    private void validateUserData() throws QVCSException {
        String branch = branchNameTextField.getText();
        String selectedTag = (String) chooseTagComboBox.getSelectedItem();
        this.tagString = selectedTag;
        if (branch == null || branch.length() == 0) {
            branchNameTextField.requestFocusInWindow();
            throw new QVCSException("You must define a branch name");
        } else {
            this.branchName = branch;
            if (0 == branch.compareTo(QVCSConstants.QVCS_TRUNK_BRANCH)) {
                branchNameTextField.requestFocusInWindow();
                throw new QVCSException("You cannot use '" + QVCSConstants.QVCS_TRUNK_BRANCH + "' as a branch name.");
            }
        }

        if (getIsTagBasedBranchFlag()) {
            if (this.tagString == null) {
                throw new QVCSException("You must choose a tag.");
            }
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bottomSpacerPanel;
    private javax.swing.JLabel branchNameLabel;
    private javax.swing.JPanel branchNamePanel;
    private javax.swing.JTextField branchNameTextField;
    private javax.swing.JComboBox branchTypeComboBox;
    private javax.swing.JLabel branchTypeLabel;
    private javax.swing.JPanel branchTypePanel;
    private javax.swing.JButton cancelButton;
    private javax.swing.JComboBox<String> chooseTagComboBox;
    private javax.swing.JLabel chooseTagLabel;
    private javax.swing.JPanel chooseTagPanel;
    private javax.swing.JTextArea describeBranchTextArea;
    private javax.swing.JPanel innerNorthPanel;
    private javax.swing.JPanel innerParentPanel;
    private javax.swing.JPanel innerSouthPanel;
    private javax.swing.JPanel leftSpacerPanel;
    private javax.swing.JButton okButton;
    private javax.swing.JPanel okCancelButtonPanel;
    private javax.swing.JLabel parentBranchLabel;
    private javax.swing.JPanel parentBranchPanel;
    private javax.swing.JTextField parentBranchTextField;
    private javax.swing.JPanel parentPanel;
    private javax.swing.JPanel rightSpacerPanel;
    private javax.swing.JPanel topSpacerPanel;
    // End of variables declaration//GEN-END:variables
}

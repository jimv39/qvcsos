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

import com.qumasoft.guitools.qwin.FilterCollection;
import com.qumasoft.guitools.qwin.QWinFrame;
import com.qumasoft.guitools.qwin.filefilter.FileFilterInterface;
import com.qumasoft.guitools.qwin.filefilter.FilterFactory;
import java.awt.Font;
import javax.swing.JOptionPane;

/**
 * Maintain file filters dialog.
 * @author Jim Voris
 */
public class MaintainFileFiltersDialog extends AbstractQWinCommandDialog {
    private static final long serialVersionUID = -6021390712338076126L;

    private final java.awt.Frame parentFrame;
    private FilterCollection selectedCollection;
    private boolean isOKFlag;
    private Font font;

    /**
     * Create a maintain file filters dialog.
     * @param serverName the server name.
     * @param parent the parent frame.
     * @param modal is this modal.
     */
    public MaintainFileFiltersDialog(String serverName, java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        parentFrame = parent;
        int fontSize = QWinFrame.getQWinFrame().getFontSize() + 1;
        font = QWinFrame.getQWinFrame().getFont(fontSize);
        initComponents();
        getRootPane().setDefaultButton(okButton);
        filterCollectionNamesComboBox.setModel(new FileFiltersMutableComboModel(serverName));
        filterCollectionNamesComboBox.setSelectedIndex(0);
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
        filterCollectionNamesPanel = new javax.swing.JPanel();
        filterCollectionCombBoxPanel = new javax.swing.JPanel();
        filterCollectionLabel = new javax.swing.JLabel();
        filterCollectionNamesComboBox = new javax.swing.JComboBox();
        filterCollectionNameButtonsPanel = new javax.swing.JPanel();
        newCollectionButton = new javax.swing.JButton();
        copyToButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        filterCollectionPanel = new javax.swing.JPanel();
        associatedWithPanel = new javax.swing.JPanel();
        associatedProjectNameLabel = new javax.swing.JLabel();
        associatedProjectNameValueLabel = new javax.swing.JLabel();
        filtersInThisCollectionPanel = new javax.swing.JPanel();
        filtersInCollectionLabel = new javax.swing.JLabel();
        filtersCollectionListScrollPane = new javax.swing.JScrollPane();
        filtersCollectionList = new javax.swing.JList();
        addEditRemoveButtonPanel = new javax.swing.JPanel();
        aerInnerButtonPanel = new javax.swing.JPanel();
        addButton = new javax.swing.JButton();
        editButton = new javax.swing.JButton();
        removeButton = new javax.swing.JButton();
        filterDataPanel = new javax.swing.JPanel();
        dataPanel = new javax.swing.JPanel();
        filterDataLabel = new javax.swing.JLabel();
        filterDataTextArea = new javax.swing.JTextArea();
        andOrPanel = new javax.swing.JPanel();
        isANDLabel = new javax.swing.JLabel();
        isAND_ORTextArea = new javax.swing.JTextArea();
        bottomButtonPanel = new javax.swing.JPanel();
        okButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();
        topSpacerPanel = new javax.swing.JPanel();
        leftSpacerPanel = new javax.swing.JPanel();
        rightSpacerPanel = new javax.swing.JPanel();
        bottomSpacerPanel = new javax.swing.JPanel();

        setTitle("Maintain Filter Collections");
        setMinimumSize(new java.awt.Dimension(650, 650));
        setModal(true);
        setPreferredSize(new java.awt.Dimension(650, 650));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                closeDialog(evt);
            }
        });

        parentPanel.setLayout(new java.awt.BorderLayout());

        filterCollectionNamesPanel.setLayout(new java.awt.BorderLayout());

        filterCollectionCombBoxPanel.setLayout(new java.awt.BorderLayout());

        filterCollectionLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterCollectionLabel.setText("Filter Collection Name:");
        filterCollectionCombBoxPanel.add(filterCollectionLabel, java.awt.BorderLayout.NORTH);

        filterCollectionNamesComboBox.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterCollectionNamesComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                filterCollectionNamesComboBoxActionPerformed(evt);
            }
        });
        filterCollectionCombBoxPanel.add(filterCollectionNamesComboBox, java.awt.BorderLayout.SOUTH);

        filterCollectionNamesPanel.add(filterCollectionCombBoxPanel, java.awt.BorderLayout.NORTH);

        filterCollectionNameButtonsPanel.setLayout(new javax.swing.BoxLayout(filterCollectionNameButtonsPanel, javax.swing.BoxLayout.Y_AXIS));

        newCollectionButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        newCollectionButton.setText("New Collection...");
        newCollectionButton.setToolTipText("Create a new filter collection.");
        newCollectionButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newCollectionButtonActionPerformed(evt);
            }
        });
        filterCollectionNameButtonsPanel.add(newCollectionButton);

        copyToButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        copyToButton.setText("Copy Collection...");
        copyToButton.setToolTipText("Copy the selected collection to a new filter collection.");
        copyToButton.setActionCommand("Copy Collection");
        copyToButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                copyToButtonActionPerformed(evt);
            }
        });
        filterCollectionNameButtonsPanel.add(copyToButton);

        deleteButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        deleteButton.setText("Delete Collection...");
        deleteButton.setToolTipText("Delete the selected filter collection.");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        filterCollectionNameButtonsPanel.add(deleteButton);

        filterCollectionNamesPanel.add(filterCollectionNameButtonsPanel, java.awt.BorderLayout.EAST);

        parentPanel.add(filterCollectionNamesPanel, java.awt.BorderLayout.NORTH);

        filterCollectionPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Filter Collection", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, font));
        filterCollectionPanel.setLayout(new java.awt.BorderLayout());

        associatedWithPanel.setLayout(new javax.swing.BoxLayout(associatedWithPanel, javax.swing.BoxLayout.X_AXIS));

        associatedProjectNameLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        associatedProjectNameLabel.setText("Associated with project:");
        associatedWithPanel.add(associatedProjectNameLabel);

        associatedProjectNameValueLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        associatedProjectNameValueLabel.setText("Test");
        associatedProjectNameValueLabel.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        associatedWithPanel.add(associatedProjectNameValueLabel);

        filterCollectionPanel.add(associatedWithPanel, java.awt.BorderLayout.NORTH);

        filtersInThisCollectionPanel.setLayout(new java.awt.BorderLayout());

        filtersInCollectionLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filtersInCollectionLabel.setText("Filters in this collection:");
        filtersInThisCollectionPanel.add(filtersInCollectionLabel, java.awt.BorderLayout.NORTH);

        filtersCollectionList.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        filtersCollectionList.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filtersCollectionList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        filtersCollectionList.setMaximumSize(new java.awt.Dimension(200, 200));
        filtersCollectionList.setMinimumSize(new java.awt.Dimension(200, 200));
        filtersCollectionList.setPreferredSize(new java.awt.Dimension(200, 200));
        filtersCollectionList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                filtersCollectionListValueChanged(evt);
            }
        });
        filtersCollectionListScrollPane.setViewportView(filtersCollectionList);

        filtersInThisCollectionPanel.add(filtersCollectionListScrollPane, java.awt.BorderLayout.CENTER);

        filterCollectionPanel.add(filtersInThisCollectionPanel, java.awt.BorderLayout.CENTER);

        addEditRemoveButtonPanel.setMinimumSize(new java.awt.Dimension(150, 348));
        addEditRemoveButtonPanel.setPreferredSize(new java.awt.Dimension(150, 348));

        aerInnerButtonPanel.setLayout(new javax.swing.BoxLayout(aerInnerButtonPanel, javax.swing.BoxLayout.Y_AXIS));

        addButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        addButton.setText("Add...");
        addButton.setToolTipText("Add filter type to filter collection");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        aerInnerButtonPanel.add(addButton);

        editButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        editButton.setText("Edit...");
        editButton.setToolTipText("Edit the selected filter");
        editButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editButtonActionPerformed(evt);
            }
        });
        aerInnerButtonPanel.add(editButton);

        removeButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        removeButton.setText("Remove");
        removeButton.setToolTipText("Remove selected filter type from filter collection");
        removeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeButtonActionPerformed(evt);
            }
        });
        aerInnerButtonPanel.add(removeButton);

        org.jdesktop.layout.GroupLayout addEditRemoveButtonPanelLayout = new org.jdesktop.layout.GroupLayout(addEditRemoveButtonPanel);
        addEditRemoveButtonPanel.setLayout(addEditRemoveButtonPanelLayout);
        addEditRemoveButtonPanelLayout.setHorizontalGroup(
            addEditRemoveButtonPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 150, Short.MAX_VALUE)
            .add(addEditRemoveButtonPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                .add(addEditRemoveButtonPanelLayout.createSequentialGroup()
                    .add(0, 0, Short.MAX_VALUE)
                    .add(aerInnerButtonPanel, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(0, 0, Short.MAX_VALUE)))
        );
        addEditRemoveButtonPanelLayout.setVerticalGroup(
            addEditRemoveButtonPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 348, Short.MAX_VALUE)
            .add(addEditRemoveButtonPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                .add(addEditRemoveButtonPanelLayout.createSequentialGroup()
                    .add(0, 0, Short.MAX_VALUE)
                    .add(aerInnerButtonPanel, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                    .add(0, 0, Short.MAX_VALUE)))
        );

        filterCollectionPanel.add(addEditRemoveButtonPanel, java.awt.BorderLayout.EAST);

        filterDataPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 15, 5));

        dataPanel.setMaximumSize(new java.awt.Dimension(124, 60));
        dataPanel.setMinimumSize(new java.awt.Dimension(124, 60));
        dataPanel.setPreferredSize(new java.awt.Dimension(124, 60));
        dataPanel.setLayout(new java.awt.BorderLayout());

        filterDataLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterDataLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        filterDataLabel.setLabelFor(filterDataTextArea);
        filterDataLabel.setText("Filter Data:");
        filterDataLabel.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        filterDataLabel.setMaximumSize(new java.awt.Dimension(100, 25));
        filterDataLabel.setMinimumSize(new java.awt.Dimension(100, 25));
        filterDataLabel.setPreferredSize(new java.awt.Dimension(100, 25));
        dataPanel.add(filterDataLabel, java.awt.BorderLayout.NORTH);

        filterDataTextArea.setEditable(false);
        filterDataTextArea.setBackground(new java.awt.Color(204, 204, 204));
        filterDataTextArea.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterDataTextArea.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        filterDataTextArea.setMaximumSize(new java.awt.Dimension(124, 30));
        filterDataTextArea.setMinimumSize(new java.awt.Dimension(124, 30));
        filterDataTextArea.setPreferredSize(new java.awt.Dimension(124, 30));
        dataPanel.add(filterDataTextArea, java.awt.BorderLayout.SOUTH);

        filterDataPanel.add(dataPanel);

        andOrPanel.setMaximumSize(new java.awt.Dimension(124, 60));
        andOrPanel.setMinimumSize(new java.awt.Dimension(124, 60));
        andOrPanel.setPreferredSize(new java.awt.Dimension(124, 60));
        andOrPanel.setLayout(new java.awt.BorderLayout());

        isANDLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        isANDLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        isANDLabel.setLabelFor(isAND_ORTextArea);
        isANDLabel.setText("AND/OR:");
        isANDLabel.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        isANDLabel.setMaximumSize(new java.awt.Dimension(100, 25));
        isANDLabel.setMinimumSize(new java.awt.Dimension(100, 25));
        isANDLabel.setPreferredSize(new java.awt.Dimension(100, 25));
        andOrPanel.add(isANDLabel, java.awt.BorderLayout.NORTH);

        isAND_ORTextArea.setEditable(false);
        isAND_ORTextArea.setBackground(new java.awt.Color(204, 204, 204));
        isAND_ORTextArea.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        isAND_ORTextArea.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        isAND_ORTextArea.setMaximumSize(new java.awt.Dimension(124, 30));
        isAND_ORTextArea.setMinimumSize(new java.awt.Dimension(124, 30));
        isAND_ORTextArea.setPreferredSize(new java.awt.Dimension(124, 30));
        andOrPanel.add(isAND_ORTextArea, java.awt.BorderLayout.SOUTH);

        filterDataPanel.add(andOrPanel);

        filterCollectionPanel.add(filterDataPanel, java.awt.BorderLayout.SOUTH);

        parentPanel.add(filterCollectionPanel, java.awt.BorderLayout.CENTER);

        okButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        okButton.setText("   OK   ");
        okButton.setMaximumSize(new java.awt.Dimension(120, 30));
        okButton.setMinimumSize(new java.awt.Dimension(120, 30));
        okButton.setPreferredSize(new java.awt.Dimension(120, 30));
        okButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                okButtonActionPerformed(evt);
            }
        });
        bottomButtonPanel.add(okButton);

        cancelButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        cancelButton.setText("Cancel");
        cancelButton.setMaximumSize(new java.awt.Dimension(120, 30));
        cancelButton.setMinimumSize(new java.awt.Dimension(120, 30));
        cancelButton.setPreferredSize(new java.awt.Dimension(120, 30));
        cancelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });
        bottomButtonPanel.add(cancelButton);

        parentPanel.add(bottomButtonPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(parentPanel, java.awt.BorderLayout.CENTER);

        topSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        topSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout topSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(topSpacerPanel);
        topSpacerPanel.setLayout(topSpacerPanelLayout);
        topSpacerPanelLayout.setHorizontalGroup(
            topSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 1683, Short.MAX_VALUE)
        );
        topSpacerPanelLayout.setVerticalGroup(
            topSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(topSpacerPanel, java.awt.BorderLayout.NORTH);

        leftSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        leftSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout leftSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(leftSpacerPanel);
        leftSpacerPanel.setLayout(leftSpacerPanelLayout);
        leftSpacerPanelLayout.setHorizontalGroup(
            leftSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 0, Short.MAX_VALUE)
        );
        leftSpacerPanelLayout.setVerticalGroup(
            leftSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 0, Short.MAX_VALUE)
        );

        getContentPane().add(leftSpacerPanel, java.awt.BorderLayout.WEST);

        rightSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        rightSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout rightSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(rightSpacerPanel);
        rightSpacerPanel.setLayout(rightSpacerPanelLayout);
        rightSpacerPanelLayout.setHorizontalGroup(
            rightSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 0, Short.MAX_VALUE)
        );
        rightSpacerPanelLayout.setVerticalGroup(
            rightSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 0, Short.MAX_VALUE)
        );

        getContentPane().add(rightSpacerPanel, java.awt.BorderLayout.EAST);

        bottomSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        bottomSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout bottomSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(bottomSpacerPanel);
        bottomSpacerPanel.setLayout(bottomSpacerPanelLayout);
        bottomSpacerPanelLayout.setHorizontalGroup(
            bottomSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 1683, Short.MAX_VALUE)
        );
        bottomSpacerPanelLayout.setVerticalGroup(
            bottomSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(bottomSpacerPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void copyToButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_copyToButtonActionPerformed
    {//GEN-HEADEREND:event_copyToButtonActionPerformed
        CopyFilterCollectionDialog copyFilterCollectionDialog = new CopyFilterCollectionDialog(parentFrame, selectedCollection);
        copyFilterCollectionDialog.setVisible(true);
        if (copyFilterCollectionDialog.getIsOK()) {
            String collectionName = copyFilterCollectionDialog.getNewCollectionName();
            String projectName = copyFilterCollectionDialog.getNewProjectName();
            boolean alreadyUsedFlag = false;

            // Make sure the collection name is not already in use...
            FileFiltersMutableComboModel model = (FileFiltersMutableComboModel) filterCollectionNamesComboBox.getModel();
            for (int i = 0; i < model.getSize(); i++) {
                FilterCollection filterCollection = model.getElementAt(i);
                if (filterCollection.getCollectionName().equals(collectionName)) {
                    alreadyUsedFlag = true;
                    break;
                }
            }
            if (alreadyUsedFlag == false) {
                FilterCollection newCollection = new FilterCollection(null, collectionName, projectName, selectedCollection);

                model.addElement(newCollection);
                model.setSelectedItem(newCollection);
            } else {
                JOptionPane.showMessageDialog(this, "The collection name you defined is already in use.", "Collection Name Already Used", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_copyToButtonActionPerformed

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_editButtonActionPerformed
    {//GEN-HEADEREND:event_editButtonActionPerformed
        int selectedIndex = filtersCollectionList.getSelectedIndex();
        if (selectedIndex != -1) {
            // We need to put up the edit flavor of the dialog...
            FileFilterInterface filter = (FileFilterInterface) filtersCollectionList.getModel().getElementAt(selectedIndex);
            DefineFilterDataDialog defineFilterDataDialog = new DefineFilterDataDialog(parentFrame, true, filter.getFilterType(), filter.getFilterData(), filter.getIsANDFilter());
            defineFilterDataDialog.setVisible(true);
            String filterType = defineFilterDataDialog.getFilterTypeString();
            String filterData = defineFilterDataDialog.getFilterDataString();
            boolean isANDFilter = defineFilterDataDialog.getIsANDFilter();

            if (filterType != null && filterData != null) {
                // Remove the old flavor of the filter...
                selectedCollection.removeFilter(filter);

                // Make the new flavor of the filter...
                FileFilterInterface newFilter = FilterFactory.buildFilter(filterType, filterData, isANDFilter, null);
                selectedCollection.addFilter(newFilter);
                filtersCollectionList.setModel(new FileFiltersListModel(selectedCollection));
                filterDataTextArea.setText("");
                isAND_ORTextArea.setText("");
            }
        }
    }//GEN-LAST:event_editButtonActionPerformed

    private void filtersCollectionListValueChanged(javax.swing.event.ListSelectionEvent evt)//GEN-FIRST:event_filtersCollectionListValueChanged
    {//GEN-HEADEREND:event_filtersCollectionListValueChanged
        int selectedIndex = filtersCollectionList.getSelectedIndex();
        if (selectedIndex != -1) {
            FileFilterInterface filter = (FileFilterInterface) filtersCollectionList.getModel().getElementAt(selectedIndex);
            filterDataTextArea.setText(filter.getFilterData());
            isAND_ORTextArea.setText(filter.getIsANDFilter()
                    ? "AND"
                    : "OR");
        }
    }//GEN-LAST:event_filtersCollectionListValueChanged

    private void newCollectionButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_newCollectionButtonActionPerformed
    {//GEN-HEADEREND:event_newCollectionButtonActionPerformed
        DefineFilterCollectionNameDialog defineFilterCollectionNameDialog = new DefineFilterCollectionNameDialog(parentFrame, true);
        defineFilterCollectionNameDialog.setVisible(true);
        if (defineFilterCollectionNameDialog.getCollectionName() != null) {
            String collectionName = defineFilterCollectionNameDialog.getCollectionName();
            String projectName = defineFilterCollectionNameDialog.getProjectName();
            boolean alreadyUsedFlag = false;

            // Make sure the collection name is not already in use...
            FileFiltersMutableComboModel model = (FileFiltersMutableComboModel) filterCollectionNamesComboBox.getModel();
            for (int i = 0; i < model.getSize(); i++) {
                FilterCollection filterCollection = model.getElementAt(i);
                if (filterCollection.getCollectionName().equals(collectionName)) {
                    alreadyUsedFlag = true;
                    break;
                }
            }
            if (alreadyUsedFlag == false) {
                FilterCollection newCollection = new FilterCollection(null, collectionName, false, projectName);
                model.addElement(newCollection);
                model.setSelectedItem(newCollection);
            } else {
                JOptionPane.showMessageDialog(this, "The collection name you defined is already in use.", "Collection Name Already Used", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_newCollectionButtonActionPerformed

    private void filterCollectionNamesComboBoxActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_filterCollectionNamesComboBoxActionPerformed
    {//GEN-HEADEREND:event_filterCollectionNamesComboBoxActionPerformed
        selectedCollection = (FilterCollection) filterCollectionNamesComboBox.getModel().getSelectedItem();
        if (selectedCollection.getIsBuiltInCollection()) {
            setForUserDefinedFilterCollection(false);
        } else {
            setForUserDefinedFilterCollection(true);
        }

        // Clear the filter data edit box.
        filterDataTextArea.setText("");
        isAND_ORTextArea.setText("");

        // Set the project that this collection is associated with
        associatedProjectNameValueLabel.setText(selectedCollection.getAssociatedProjectName());

        // Set the model for the list box.
        filtersCollectionList.setModel(new FileFiltersListModel(selectedCollection));
    }//GEN-LAST:event_filterCollectionNamesComboBoxActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_deleteButtonActionPerformed
    {//GEN-HEADEREND:event_deleteButtonActionPerformed
        // The user wants to delete a filter collection.
        // Ask them before we do it.
        FilterCollection collectionToDelete = (FilterCollection) filterCollectionNamesComboBox.getModel().getSelectedItem();
        FileFiltersMutableComboModel model = (FileFiltersMutableComboModel) filterCollectionNamesComboBox.getModel();
        String collectionName = collectionToDelete.getCollectionName();
        int result = JOptionPane.showConfirmDialog(null, "Delete the '" + collectionName + "' collection", "Please Choose", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            model.removeElement(collectionToDelete);
            filterCollectionNamesComboBox.setSelectedIndex(0);
        }
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_cancelButtonActionPerformed
    {//GEN-HEADEREND:event_cancelButtonActionPerformed
        closeDialog(null);
    }//GEN-LAST:event_cancelButtonActionPerformed

    private void okButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_okButtonActionPerformed
    {//GEN-HEADEREND:event_okButtonActionPerformed
        isOKFlag = true;
        closeDialog(null);
    }//GEN-LAST:event_okButtonActionPerformed

    private void removeButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_removeButtonActionPerformed
    {//GEN-HEADEREND:event_removeButtonActionPerformed
        int selectedIndex = filtersCollectionList.getSelectedIndex();
        if (selectedIndex != -1) {
            FileFilterInterface filter = (FileFilterInterface) filtersCollectionList.getModel().getElementAt(selectedIndex);
            selectedCollection.removeFilter(filter);
            filtersCollectionList.setModel(new FileFiltersListModel(selectedCollection));
            filterDataTextArea.setText("");
            isAND_ORTextArea.setText("");
        }
    }//GEN-LAST:event_removeButtonActionPerformed

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_addButtonActionPerformed
    {//GEN-HEADEREND:event_addButtonActionPerformed
        DefineFilterDataDialog defineFilterDataDialog = new DefineFilterDataDialog(parentFrame, true);
        defineFilterDataDialog.setVisible(true);
        String filterType = defineFilterDataDialog.getFilterTypeString();
        String filterData = defineFilterDataDialog.getFilterDataString();
        boolean isANDFilter = defineFilterDataDialog.getIsANDFilter();
        if (filterType != null && filterData != null) {
            FileFilterInterface filter = FilterFactory.buildFilter(filterType, filterData, isANDFilter, null);
            selectedCollection.addFilter(filter);
            filtersCollectionList.setModel(new FileFiltersListModel(selectedCollection));
            filterDataTextArea.setText("");
            isAND_ORTextArea.setText("");
        }
    }//GEN-LAST:event_addButtonActionPerformed

    /**
     * Closes the dialog
     */
    private void closeDialog(java.awt.event.WindowEvent evt)//GEN-FIRST:event_closeDialog
    {
        setVisible(false);
        dispose();
    }//GEN-LAST:event_closeDialog

    @Override
    public void dismissDialog() {
        cancelButtonActionPerformed(null);
    }

    private void setForUserDefinedFilterCollection(boolean flag) {
        deleteButton.setEnabled(flag);
        removeButton.setEnabled(flag);
        addButton.setEnabled(flag);
        editButton.setEnabled(flag);
    }

    public boolean getIsOK() {
        return isOKFlag;
    }

    public FilterCollection[] getFilterCollections() {
        FileFiltersMutableComboModel model = (FileFiltersMutableComboModel) filterCollectionNamesComboBox.getModel();
        int size = model.getSize();
        FilterCollection[] filterCollections = new FilterCollection[size];
        for (int i = 0; i < model.getSize(); i++) {
            filterCollections[i] = model.getElementAt(i);
        }
        return filterCollections;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JPanel addEditRemoveButtonPanel;
    private javax.swing.JPanel aerInnerButtonPanel;
    private javax.swing.JPanel andOrPanel;
    private javax.swing.JLabel associatedProjectNameLabel;
    private javax.swing.JLabel associatedProjectNameValueLabel;
    private javax.swing.JPanel associatedWithPanel;
    private javax.swing.JPanel bottomButtonPanel;
    private javax.swing.JPanel bottomSpacerPanel;
    private javax.swing.JButton cancelButton;
    private javax.swing.JButton copyToButton;
    private javax.swing.JPanel dataPanel;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton editButton;
    private javax.swing.JPanel filterCollectionCombBoxPanel;
    private javax.swing.JLabel filterCollectionLabel;
    private javax.swing.JPanel filterCollectionNameButtonsPanel;
    private javax.swing.JComboBox filterCollectionNamesComboBox;
    private javax.swing.JPanel filterCollectionNamesPanel;
    private javax.swing.JPanel filterCollectionPanel;
    private javax.swing.JLabel filterDataLabel;
    private javax.swing.JPanel filterDataPanel;
    private javax.swing.JTextArea filterDataTextArea;
    private javax.swing.JList filtersCollectionList;
    private javax.swing.JScrollPane filtersCollectionListScrollPane;
    private javax.swing.JLabel filtersInCollectionLabel;
    private javax.swing.JPanel filtersInThisCollectionPanel;
    private javax.swing.JLabel isANDLabel;
    private javax.swing.JTextArea isAND_ORTextArea;
    private javax.swing.JPanel leftSpacerPanel;
    private javax.swing.JButton newCollectionButton;
    private javax.swing.JButton okButton;
    private javax.swing.JPanel parentPanel;
    private javax.swing.JButton removeButton;
    private javax.swing.JPanel rightSpacerPanel;
    private javax.swing.JPanel topSpacerPanel;
    // End of variables declaration//GEN-END:variables
}

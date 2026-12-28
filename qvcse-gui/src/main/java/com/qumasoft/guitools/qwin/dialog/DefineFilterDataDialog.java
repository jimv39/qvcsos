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

/**
 * Define filter data dialog.
 * @author Jim Voris
 */
public class DefineFilterDataDialog extends AbstractQWinCommandDialog {
    private static final long serialVersionUID = 1364213962367333755L;

    private String filterTypeString;
    private String filterDataString;
    private boolean isAndFilterFlag;

    /**
     * Create a new define filter data dialog. Use this for creating new filters.
     * @param parent the parent frame.
     * @param modal is this modal.
     */
    public DefineFilterDataDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        getRootPane().setDefaultButton(okButton);
        filterTypesComboBox.setModel(new FileFilterTypesComboModel());
        andFilterRadioButton.setSelected(true);
        setFont();
        center();
    }

    /**
     * Create a new define filter data dialog. Use this for editing existing filters.
     * @param parent the parent frame.
     * @param modal is this modal.
     * @param filterType the type of filter.
     * @param filterData the filter data.
     * @param isANDFilter is this an 'AND' filter.
     */
    public DefineFilterDataDialog(java.awt.Frame parent, boolean modal, String filterType, String filterData, boolean isANDFilter) {
        this(parent, modal);
        if (isANDFilter) {
            andFilterRadioButton.setSelected(true);
            orFilterRadioButton.setSelected(false);
            isAndFilterFlag = true;
        } else {
            orFilterRadioButton.setSelected(true);
            andFilterRadioButton.setSelected(false);
            isAndFilterFlag = false;
        }
        filterTypesComboBox.setSelectedItem(filterType);
        filterDataTextField.setText(filterData);
    }

    /**
     * This method is called from within the constructor to initialize the form. WARNING: Do NOT modify this code. The content of this method is always regenerated
     * by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        parentPanel = new javax.swing.JPanel();
        innerParentPanel = new javax.swing.JPanel();
        filterTypePanel = new javax.swing.JPanel();
        filterTypeLabel = new javax.swing.JLabel();
        filterTypesComboBox = new javax.swing.JComboBox();
        filterDataPanel = new javax.swing.JPanel();
        filterDataLabel = new javax.swing.JLabel();
        filterDataTextField = new javax.swing.JTextField();
        andOrPanel = new javax.swing.JPanel();
        andFilterRadioButton = new javax.swing.JRadioButton();
        orFilterRadioButton = new javax.swing.JRadioButton();
        okCancelButtonPanel = new javax.swing.JPanel();
        okButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();
        topSpacerPanel = new javax.swing.JPanel();
        leftSpacerPanel = new javax.swing.JPanel();
        rightSpacerPanel = new javax.swing.JPanel();
        bottomSpacerPanel = new javax.swing.JPanel();

        setTitle("Define Filter");
        setMinimumSize(new java.awt.Dimension(500, 400));
        setModal(true);
        setPreferredSize(new java.awt.Dimension(500, 400));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                closeDialog(evt);
            }
        });

        parentPanel.setLayout(new java.awt.BorderLayout());

        innerParentPanel.setLayout(new javax.swing.BoxLayout(innerParentPanel, javax.swing.BoxLayout.Y_AXIS));

        filterTypePanel.setMaximumSize(new java.awt.Dimension(2147483647, 80));
        filterTypePanel.setMinimumSize(new java.awt.Dimension(144, 80));
        filterTypePanel.setPreferredSize(new java.awt.Dimension(500, 80));
        filterTypePanel.setLayout(new java.awt.BorderLayout());

        filterTypeLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterTypeLabel.setText("Filter Type:");
        filterTypePanel.add(filterTypeLabel, java.awt.BorderLayout.NORTH);

        filterTypesComboBox.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterTypePanel.add(filterTypesComboBox, java.awt.BorderLayout.SOUTH);

        innerParentPanel.add(filterTypePanel);

        filterDataPanel.setMaximumSize(new java.awt.Dimension(2147483647, 80));
        filterDataPanel.setMinimumSize(new java.awt.Dimension(144, 80));
        filterDataPanel.setPreferredSize(new java.awt.Dimension(500, 80));
        filterDataPanel.setLayout(new java.awt.BorderLayout());

        filterDataLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterDataLabel.setText("Filter Data:");
        filterDataPanel.add(filterDataLabel, java.awt.BorderLayout.NORTH);

        filterDataTextField.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterDataTextField.setToolTipText("Enter the data that defines the criteria for this filter.");
        filterDataPanel.add(filterDataTextField, java.awt.BorderLayout.SOUTH);

        innerParentPanel.add(filterDataPanel);

        andOrPanel.setMaximumSize(new java.awt.Dimension(2147483647, 80));
        andOrPanel.setMinimumSize(new java.awt.Dimension(144, 80));
        andOrPanel.setPreferredSize(new java.awt.Dimension(500, 80));

        andFilterRadioButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        andFilterRadioButton.setText("AND filter");
        andFilterRadioButton.setToolTipText("AND this filter with others");
        andFilterRadioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                andFilterRadioButtonActionPerformed(evt);
            }
        });
        andOrPanel.add(andFilterRadioButton);

        orFilterRadioButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        orFilterRadioButton.setText("OR filter");
        orFilterRadioButton.setToolTipText("OR this filter with others");
        orFilterRadioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orFilterRadioButtonActionPerformed(evt);
            }
        });
        andOrPanel.add(orFilterRadioButton);

        innerParentPanel.add(andOrPanel);

        parentPanel.add(innerParentPanel, java.awt.BorderLayout.CENTER);

        okButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        okButton.setText("   OK   ");
        okButton.setMaximumSize(new java.awt.Dimension(144, 32));
        okButton.setMinimumSize(new java.awt.Dimension(144, 32));
        okButton.setPreferredSize(new java.awt.Dimension(144, 32));
        okButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                okButtonActionPerformed(evt);
            }
        });
        okCancelButtonPanel.add(okButton);

        cancelButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        cancelButton.setText("Cancel");
        cancelButton.setMaximumSize(new java.awt.Dimension(144, 32));
        cancelButton.setMinimumSize(new java.awt.Dimension(144, 32));
        cancelButton.setPreferredSize(new java.awt.Dimension(144, 32));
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
            .add(0, 1414, Short.MAX_VALUE)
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
            .add(0, 0, Short.MAX_VALUE)
        );
        leftSpacerPanelLayout.setVerticalGroup(
            leftSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 0, Short.MAX_VALUE)
        );

        getContentPane().add(leftSpacerPanel, java.awt.BorderLayout.WEST);

        rightSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));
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

        bottomSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));
        bottomSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        bottomSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout bottomSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(bottomSpacerPanel);
        bottomSpacerPanel.setLayout(bottomSpacerPanelLayout);
        bottomSpacerPanelLayout.setHorizontalGroup(
            bottomSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 1414, Short.MAX_VALUE)
        );
        bottomSpacerPanelLayout.setVerticalGroup(
            bottomSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(bottomSpacerPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void orFilterRadioButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_orFilterRadioButtonActionPerformed
    {//GEN-HEADEREND:event_orFilterRadioButtonActionPerformed
        andFilterRadioButton.setSelected(false);
    }//GEN-LAST:event_orFilterRadioButtonActionPerformed

    private void andFilterRadioButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_andFilterRadioButtonActionPerformed
    {//GEN-HEADEREND:event_andFilterRadioButtonActionPerformed
        orFilterRadioButton.setSelected(false);
    }//GEN-LAST:event_andFilterRadioButtonActionPerformed

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_cancelButtonActionPerformed
    {//GEN-HEADEREND:event_cancelButtonActionPerformed
        filterTypeString = null;
        filterDataString = null;
        closeDialog(null);
    }//GEN-LAST:event_cancelButtonActionPerformed

    private void okButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_okButtonActionPerformed
    {//GEN-HEADEREND:event_okButtonActionPerformed
        filterTypeString = (String) filterTypesComboBox.getModel().getSelectedItem();
        filterDataString = filterDataTextField.getText();
        isAndFilterFlag = andFilterRadioButton.isSelected();

        closeDialog(null);
    }//GEN-LAST:event_okButtonActionPerformed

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

    public String getFilterTypeString() {
        return filterTypeString;
    }

    public String getFilterDataString() {
        return filterDataString;
    }

    public boolean getIsANDFilter() {
        return isAndFilterFlag;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton andFilterRadioButton;
    private javax.swing.JPanel andOrPanel;
    private javax.swing.JPanel bottomSpacerPanel;
    private javax.swing.JButton cancelButton;
    private javax.swing.JLabel filterDataLabel;
    private javax.swing.JPanel filterDataPanel;
    private javax.swing.JTextField filterDataTextField;
    private javax.swing.JLabel filterTypeLabel;
    private javax.swing.JPanel filterTypePanel;
    private javax.swing.JComboBox filterTypesComboBox;
    private javax.swing.JPanel innerParentPanel;
    private javax.swing.JPanel leftSpacerPanel;
    private javax.swing.JButton okButton;
    private javax.swing.JPanel okCancelButtonPanel;
    private javax.swing.JRadioButton orFilterRadioButton;
    private javax.swing.JPanel parentPanel;
    private javax.swing.JPanel rightSpacerPanel;
    private javax.swing.JPanel topSpacerPanel;
    // End of variables declaration//GEN-END:variables
}

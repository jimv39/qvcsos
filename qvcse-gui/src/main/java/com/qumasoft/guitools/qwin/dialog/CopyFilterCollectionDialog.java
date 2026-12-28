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
import java.awt.Font;

/**
 * Copy filter collection dialog.
 * @author Jim Voris
 */
public class CopyFilterCollectionDialog extends AbstractQWinCommandDialog {
    private static final long serialVersionUID = -8086615411641643407L;

    private String collectionName;
    private String projectName;
    private boolean isOKFlag;
    private Font font;

    /**
     * Create a copy filter collection dialog.
     * @param parent the parent frame.
     * @param existingCollection the collection to copy.
     */
    public CopyFilterCollectionDialog(java.awt.Frame parent, FilterCollection existingCollection) {
        super(parent, true);
        int fontSize = QWinFrame.getQWinFrame().getFontSize() + 1;
        font = QWinFrame.getQWinFrame().getFont(fontSize);
        initComponents();
        getRootPane().setDefaultButton(okButton);
        populateComponents(existingCollection);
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
        fromThisCollectionPanel = new javax.swing.JPanel();
        filterCollectionNamePanel = new javax.swing.JPanel();
        filterCollectionNameLabel = new javax.swing.JLabel();
        filterCollectionNameValueLabel = new javax.swing.JLabel();
        filterCollectionProjectPanel = new javax.swing.JPanel();
        filterCollectionProjectLabel = new javax.swing.JLabel();
        filterCollectionProjectValueLabel = new javax.swing.JLabel();
        toThisCollectionPanel = new javax.swing.JPanel();
        newFilterCollectionNamePanel = new javax.swing.JPanel();
        newFilterCollectionNameLabel = new javax.swing.JLabel();
        newCollectionNameTextArea = new javax.swing.JTextArea();
        newFilterCollectionProjectPanel = new javax.swing.JPanel();
        newFilterCollectionProjectLabel = new javax.swing.JLabel();
        newProjectNameComboBox = new javax.swing.JComboBox();
        okCancelPanel = new javax.swing.JPanel();
        okButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();
        topSpacerPanel = new javax.swing.JPanel();
        leftSpacerPanel = new javax.swing.JPanel();
        rightSpacerPanel = new javax.swing.JPanel();
        bottomSpacerPanel = new javax.swing.JPanel();

        setTitle("Copy Filter Collection");
        setMaximumSize(new java.awt.Dimension(2147483647, 800));
        setMinimumSize(new java.awt.Dimension(700, 570));
        setModal(true);
        setPreferredSize(new java.awt.Dimension(700, 570));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                closeDialog(evt);
            }
        });

        parentPanel.setMaximumSize(new java.awt.Dimension(2147483647, 500));
        parentPanel.setMinimumSize(new java.awt.Dimension(500, 500));
        parentPanel.setPreferredSize(new java.awt.Dimension(500, 500));
        parentPanel.setLayout(new java.awt.BorderLayout());

        fromThisCollectionPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, " From Filter Collection: ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, font));
        fromThisCollectionPanel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        fromThisCollectionPanel.setLayout(new javax.swing.BoxLayout(fromThisCollectionPanel, javax.swing.BoxLayout.Y_AXIS));

        filterCollectionNamePanel.setLayout(new java.awt.BorderLayout());

        filterCollectionNameLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterCollectionNameLabel.setText("Existing filter collection name:");
        filterCollectionNamePanel.add(filterCollectionNameLabel, java.awt.BorderLayout.NORTH);

        filterCollectionNameValueLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterCollectionNameValueLabel.setText("test");
        filterCollectionNameValueLabel.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        filterCollectionNamePanel.add(filterCollectionNameValueLabel, java.awt.BorderLayout.SOUTH);

        fromThisCollectionPanel.add(filterCollectionNamePanel);

        filterCollectionProjectPanel.setLayout(new java.awt.BorderLayout());

        filterCollectionProjectLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterCollectionProjectLabel.setText("Existing filter collection is associated with this project:");
        filterCollectionProjectPanel.add(filterCollectionProjectLabel, java.awt.BorderLayout.NORTH);

        filterCollectionProjectValueLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        filterCollectionProjectValueLabel.setText("test");
        filterCollectionProjectValueLabel.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        filterCollectionProjectPanel.add(filterCollectionProjectValueLabel, java.awt.BorderLayout.SOUTH);

        fromThisCollectionPanel.add(filterCollectionProjectPanel);

        parentPanel.add(fromThisCollectionPanel, java.awt.BorderLayout.NORTH);

        toThisCollectionPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, " To Filter Collection: ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, font));
        toThisCollectionPanel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        toThisCollectionPanel.setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));
        toThisCollectionPanel.setMinimumSize(new java.awt.Dimension(259, 140));
        toThisCollectionPanel.setPreferredSize(new java.awt.Dimension(672, 140));
        toThisCollectionPanel.setLayout(new javax.swing.BoxLayout(toThisCollectionPanel, javax.swing.BoxLayout.Y_AXIS));

        newFilterCollectionNamePanel.setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));
        newFilterCollectionNamePanel.setMinimumSize(new java.awt.Dimension(200, 38));
        newFilterCollectionNamePanel.setPreferredSize(new java.awt.Dimension(200, 100));
        newFilterCollectionNamePanel.setLayout(new java.awt.BorderLayout());

        newFilterCollectionNameLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        newFilterCollectionNameLabel.setText("New filter collection name:");
        newFilterCollectionNamePanel.add(newFilterCollectionNameLabel, java.awt.BorderLayout.NORTH);

        newCollectionNameTextArea.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        newCollectionNameTextArea.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        newCollectionNameTextArea.setMaximumSize(new java.awt.Dimension(2, 17));
        newFilterCollectionNamePanel.add(newCollectionNameTextArea, java.awt.BorderLayout.SOUTH);

        toThisCollectionPanel.add(newFilterCollectionNamePanel);

        newFilterCollectionProjectPanel.setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));
        newFilterCollectionProjectPanel.setMinimumSize(new java.awt.Dimension(259, 38));
        newFilterCollectionProjectPanel.setPreferredSize(new java.awt.Dimension(333, 100));
        newFilterCollectionProjectPanel.setLayout(new java.awt.BorderLayout());

        newFilterCollectionProjectLabel.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        newFilterCollectionProjectLabel.setText("Associate new filter collection with this project:");
        newFilterCollectionProjectPanel.add(newFilterCollectionProjectLabel, java.awt.BorderLayout.NORTH);
        newFilterCollectionProjectPanel.add(newProjectNameComboBox, java.awt.BorderLayout.SOUTH);

        toThisCollectionPanel.add(newFilterCollectionProjectPanel);

        parentPanel.add(toThisCollectionPanel, java.awt.BorderLayout.LINE_START);

        okButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        okButton.setText("   OK   ");
        okButton.setMaximumSize(new java.awt.Dimension(120, 32));
        okButton.setMinimumSize(new java.awt.Dimension(120, 32));
        okButton.setPreferredSize(new java.awt.Dimension(120, 32));
        okButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                okButtonActionPerformed(evt);
            }
        });
        okCancelPanel.add(okButton);

        cancelButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        cancelButton.setText("Cancel");
        cancelButton.setMaximumSize(new java.awt.Dimension(120, 32));
        cancelButton.setMinimumSize(new java.awt.Dimension(120, 32));
        cancelButton.setPreferredSize(new java.awt.Dimension(120, 32));
        cancelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });
        okCancelPanel.add(cancelButton);

        parentPanel.add(okCancelPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(parentPanel, java.awt.BorderLayout.CENTER);

        topSpacerPanel.setMaximumSize(new java.awt.Dimension(10, 10));
        topSpacerPanel.setMinimumSize(new java.awt.Dimension(10, 10));
        topSpacerPanel.setPreferredSize(new java.awt.Dimension(10, 10));

        org.jdesktop.layout.GroupLayout topSpacerPanelLayout = new org.jdesktop.layout.GroupLayout(topSpacerPanel);
        topSpacerPanel.setLayout(topSpacerPanelLayout);
        topSpacerPanelLayout.setHorizontalGroup(
            topSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 0, Short.MAX_VALUE)
        );
        topSpacerPanelLayout.setVerticalGroup(
            topSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 0, Short.MAX_VALUE)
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
            .add(0, 0, Short.MAX_VALUE)
        );
        bottomSpacerPanelLayout.setVerticalGroup(
            bottomSpacerPanelLayout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(0, 0, Short.MAX_VALUE)
        );

        getContentPane().add(bottomSpacerPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_cancelButtonActionPerformed
    {//GEN-HEADEREND:event_cancelButtonActionPerformed
        collectionName = null;
        isOKFlag = false;
        closeDialog(null);
    }//GEN-LAST:event_cancelButtonActionPerformed

    private void okButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_okButtonActionPerformed
    {//GEN-HEADEREND:event_okButtonActionPerformed
        collectionName = newCollectionNameTextArea.getText();
        projectName = (String) newProjectNameComboBox.getSelectedItem();
        isOKFlag = true;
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

    public String getNewCollectionName() {
        return collectionName;
    }

    public String getNewProjectName() {
        return projectName;
    }

    public boolean getIsOK() {
        return isOKFlag;
    }

    private void populateComponents(FilterCollection existingCollection) {
        filterCollectionNameValueLabel.setText(existingCollection.getCollectionName());
        filterCollectionProjectValueLabel.setText(existingCollection.getAssociatedProjectName());
        newProjectNameComboBox.setModel(new ProjectNamesComboModel());
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bottomSpacerPanel;
    private javax.swing.JButton cancelButton;
    private javax.swing.JLabel filterCollectionNameLabel;
    private javax.swing.JPanel filterCollectionNamePanel;
    private javax.swing.JLabel filterCollectionNameValueLabel;
    private javax.swing.JLabel filterCollectionProjectLabel;
    private javax.swing.JPanel filterCollectionProjectPanel;
    private javax.swing.JLabel filterCollectionProjectValueLabel;
    private javax.swing.JPanel fromThisCollectionPanel;
    private javax.swing.JPanel leftSpacerPanel;
    private javax.swing.JTextArea newCollectionNameTextArea;
    private javax.swing.JLabel newFilterCollectionNameLabel;
    private javax.swing.JPanel newFilterCollectionNamePanel;
    private javax.swing.JLabel newFilterCollectionProjectLabel;
    private javax.swing.JPanel newFilterCollectionProjectPanel;
    private javax.swing.JComboBox newProjectNameComboBox;
    private javax.swing.JButton okButton;
    private javax.swing.JPanel okCancelPanel;
    private javax.swing.JPanel parentPanel;
    private javax.swing.JPanel rightSpacerPanel;
    private javax.swing.JPanel toThisCollectionPanel;
    private javax.swing.JPanel topSpacerPanel;
    // End of variables declaration//GEN-END:variables
}

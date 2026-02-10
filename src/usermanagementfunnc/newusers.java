


package usermanagementfunnc;

import admindashboardfunc.*;
import admin.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import config.config;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import users.*;


public class newusers extends javax.swing.JFrame {

    
    public newusers() {
         initComponents();
        loadUsers();
        usersTable.setSelectionMode(
    javax.swing.ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        
        
    }

    
    
    private void loadUsers() {
        String[] columns = {"Username", "Email", "Role", "Status"};
        try {
    javax.swing.UIManager.setLookAndFeel(
        "javax.swing.plaf.nimbus.NimbusLookAndFeel"
    );
} catch (Exception e) {
    e.printStackTrace();
}
  
    DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            
            return column == 2 || column == 3;
        }
    };
    usersTable.setModel(model);
    usersTable.setBackground(Color.WHITE);
usersTable.setForeground(Color.DARK_GRAY);
usersTable.setRowHeight(28);
usersTable.setSelectionBackground(new Color(230, 240, 255));
usersTable.setSelectionForeground(Color.BLACK);
usersTable.setGridColor(new Color(220, 220, 220));

// REMOVE UGLY BORDER
usersTable.setBorder(null);
usersTable.setShowVerticalLines(false);

// HEADER STYLE
usersTable.getTableHeader().setBackground(new Color(245, 245, 245));
usersTable.getTableHeader().setForeground(Color.BLACK);
usersTable.getTableHeader().setFont(
    new Font("Segoe UI", Font.BOLD, 12)
);
    

    try {
        Connection db = config.connect();
        String sql = "SELECT username, email, role, status FROM users";
        PreparedStatement pst = db.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("username"),
                rs.getString("email"),
                rs.getString("role"),
                rs.getString("status")
            });
        }
        rs.close();
        pst.close();
        db.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
    }
}
   
    private void saveChanges() {
          int[] rows = usersTable.getSelectedRows();

    if (rows.length == 0) {
        JOptionPane.showMessageDialog(this, "Select user(s) first.");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) usersTable.getModel();

    try {
        Connection db = config.connect();
        PreparedStatement pst = db.prepareStatement(
            "UPDATE users SET role = ?, status = ? WHERE username = ?"
        );

        for (int r : rows) {
            String username = model.getValueAt(r, 0).toString(); // Username
            String role     = model.getValueAt(r, 2).toString(); // Role
            String status   = model.getValueAt(r, 3).toString(); // Status

            pst.setString(1, role);
            pst.setString(2, status);
            pst.setString(3, username);
            pst.addBatch();
        }

        pst.executeBatch();
        pst.close();
        db.close();

        JOptionPane.showMessageDialog(this, "Selected users updated successfully!");
        loadUsers();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Update failed: " + e.getMessage());
    }
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        saveBtn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        usersTable = new javax.swing.JTable();
        adminBtn = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        newuserBtn = new javax.swing.JButton();
        totalordersBtn = new javax.swing.JButton();
        totalsalesBtn = new javax.swing.JButton();
        totalproductsBtn = new javax.swing.JButton();
        lowstockBtn = new javax.swing.JButton();
        profile = new javax.swing.JButton();
        approvedBtn = new javax.swing.JButton();

        jLabel5.setText("jLabel5");

        jLabel7.setText("jLabel7");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(600, 500));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        saveBtn.setBackground(new java.awt.Color(255, 255, 255));
        saveBtn.setText("Save ");
        saveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveBtnActionPerformed(evt);
            }
        });
        jPanel1.add(saveBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 370, -1, -1));

        jScrollPane2.setBorder(null);

        usersTable.setForeground(new java.awt.Color(204, 204, 204));
        usersTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Username", "Email", "Role", "Status"
            }
        ));
        usersTable.setGridColor(new java.awt.Color(204, 204, 204));
        usersTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(usersTable);

        jScrollPane2.setViewportView(jScrollPane1);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 100, 450, 220));

        adminBtn.setText("Admin");
        adminBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminBtnActionPerformed(evt);
            }
        });
        jPanel1.add(adminBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 370, -1, -1));

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        newuserBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        newuserBtn.setForeground(new java.awt.Color(255, 255, 255));
        newuserBtn.setText("New Users");
        newuserBtn.setContentAreaFilled(false);
        newuserBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newuserBtnActionPerformed(evt);
            }
        });
        jPanel2.add(newuserBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, -1, -1));

        totalordersBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        totalordersBtn.setForeground(new java.awt.Color(255, 255, 255));
        totalordersBtn.setText("Total orders");
        totalordersBtn.setContentAreaFilled(false);
        totalordersBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalordersBtnActionPerformed(evt);
            }
        });
        jPanel2.add(totalordersBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        totalsalesBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        totalsalesBtn.setForeground(new java.awt.Color(255, 255, 255));
        totalsalesBtn.setText("Total Sales");
        totalsalesBtn.setContentAreaFilled(false);
        totalsalesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalsalesBtnActionPerformed(evt);
            }
        });
        jPanel2.add(totalsalesBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, -1, -1));

        totalproductsBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        totalproductsBtn.setForeground(new java.awt.Color(255, 255, 255));
        totalproductsBtn.setText("Total Products ");
        totalproductsBtn.setContentAreaFilled(false);
        totalproductsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalproductsBtnActionPerformed(evt);
            }
        });
        jPanel2.add(totalproductsBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, -1, -1));

        lowstockBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        lowstockBtn.setForeground(new java.awt.Color(255, 255, 255));
        lowstockBtn.setText("Low stock alert");
        lowstockBtn.setContentAreaFilled(false);
        lowstockBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lowstockBtnActionPerformed(evt);
            }
        });
        jPanel2.add(lowstockBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, -1, -1));

        profile.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        profile.setForeground(new java.awt.Color(255, 255, 255));
        profile.setText("Profile");
        profile.setContentAreaFilled(false);
        profile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                profileActionPerformed(evt);
            }
        });
        jPanel2.add(profile, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 210, 500));

        approvedBtn.setText("Approved");
        approvedBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                approvedBtnActionPerformed(evt);
            }
        });
        jPanel1.add(approvedBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 370, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void totalproductsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalproductsBtnActionPerformed
        new totalproducts().setVisible(true);
       this.dispose();
    }//GEN-LAST:event_totalproductsBtnActionPerformed

    private void totalordersBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalordersBtnActionPerformed
        new adminhome().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_totalordersBtnActionPerformed

    private void totalsalesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalsalesBtnActionPerformed
       new totalsales().setVisible(true);
       this.dispose();
    }//GEN-LAST:event_totalsalesBtnActionPerformed

    private void newuserBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newuserBtnActionPerformed
        
    }//GEN-LAST:event_newuserBtnActionPerformed

    private void lowstockBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lowstockBtnActionPerformed
       new lowstock().setVisible(true);
       this.dispose();
    }//GEN-LAST:event_lowstockBtnActionPerformed

    private void styleComboBox(JComboBox<?> combo) {
    combo.setBackground(Color.WHITE);
    combo.setForeground(Color.DARK_GRAY);
    combo.setBorder(
        BorderFactory.createLineBorder(
            new Color(200, 200, 200), 1, true
        )
    );
}
    
    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
       saveChanges();
    }//GEN-LAST:event_saveBtnActionPerformed

    private void adminBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminBtnActionPerformed
       int[] rows = usersTable.getSelectedRows();

    if (rows.length == 0) {
        JOptionPane.showMessageDialog(this, "Please select user(s) first.");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) usersTable.getModel();

    for (int r : rows) {
        model.setValueAt("Admin", r, 2); // column 2 = Role
    }
    }//GEN-LAST:event_adminBtnActionPerformed

    private void approvedBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_approvedBtnActionPerformed
        int[] rows = usersTable.getSelectedRows();

    if (rows.length == 0) {
        JOptionPane.showMessageDialog(this, "Please select user(s) first.");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) usersTable.getModel();

    for (int r : rows) {
        model.setValueAt("Approved", r, 3); // column 3 = Status
    }
    }//GEN-LAST:event_approvedBtnActionPerformed

    private void profileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_profileActionPerformed
        new main.adminprofile().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_profileActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(newusers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(newusers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(newusers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(newusers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new newusers().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton adminBtn;
    private javax.swing.JButton approvedBtn;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton lowstockBtn;
    private javax.swing.JButton newuserBtn;
    private javax.swing.JButton profile;
    private javax.swing.JButton saveBtn;
    private javax.swing.JButton totalordersBtn;
    private javax.swing.JButton totalproductsBtn;
    private javax.swing.JButton totalsalesBtn;
    private javax.swing.JTable usersTable;
    // End of variables declaration//GEN-END:variables

}

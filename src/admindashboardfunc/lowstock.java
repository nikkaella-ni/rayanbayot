package admindashboardfunc;

import admin.*;
import main.Session;
import users.*;


public class lowstock extends javax.swing.JFrame {

    
    public lowstock() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        activitiesBtn = new javax.swing.JButton();
        totalordersBtn = new javax.swing.JButton();
        totalsalesBtn = new javax.swing.JButton();
        totalproductsBtn = new javax.swing.JButton();
        ordersBtn = new javax.swing.JButton();
        profile = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        jLabel5.setText("jLabel5");

        jLabel7.setText("jLabel7");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(600, 500));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(102, 102, 102));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        activitiesBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        activitiesBtn.setForeground(new java.awt.Color(255, 255, 255));
        activitiesBtn.setText("New Users");
        activitiesBtn.setContentAreaFilled(false);
        activitiesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                activitiesBtnActionPerformed(evt);
            }
        });
        jPanel4.add(activitiesBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, -1, -1));

        totalordersBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        totalordersBtn.setForeground(new java.awt.Color(255, 255, 255));
        totalordersBtn.setText("Total orders");
        totalordersBtn.setContentAreaFilled(false);
        totalordersBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalordersBtnActionPerformed(evt);
            }
        });
        jPanel4.add(totalordersBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        totalsalesBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        totalsalesBtn.setForeground(new java.awt.Color(255, 255, 255));
        totalsalesBtn.setText("Total Sales");
        totalsalesBtn.setContentAreaFilled(false);
        totalsalesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalsalesBtnActionPerformed(evt);
            }
        });
        jPanel4.add(totalsalesBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, -1, -1));

        totalproductsBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        totalproductsBtn.setForeground(new java.awt.Color(255, 255, 255));
        totalproductsBtn.setText("Total Products ");
        totalproductsBtn.setContentAreaFilled(false);
        totalproductsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalproductsBtnActionPerformed(evt);
            }
        });
        jPanel4.add(totalproductsBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, -1, -1));

        ordersBtn.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        ordersBtn.setForeground(new java.awt.Color(255, 255, 255));
        ordersBtn.setText("Low stock alert");
        ordersBtn.setContentAreaFilled(false);
        ordersBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ordersBtnActionPerformed(evt);
            }
        });
        jPanel4.add(ordersBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, -1, -1));

        profile.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        profile.setForeground(new java.awt.Color(255, 255, 255));
        profile.setText("Profile");
        profile.setContentAreaFilled(false);
        profile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                profileActionPerformed(evt);
            }
        });
        jPanel4.add(profile, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, -1, -1));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 500));

        jLabel1.setFont(new java.awt.Font("Arial Black", 0, 18)); // NOI18N
        jLabel1.setText("Low Stock Alert");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 10, 210, 120));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void activitiesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_activitiesBtnActionPerformed
        new newusers().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_activitiesBtnActionPerformed

    private void totalordersBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalordersBtnActionPerformed
        new adminhome().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_totalordersBtnActionPerformed

    private void totalsalesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalsalesBtnActionPerformed
        new lowstock().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_totalsalesBtnActionPerformed

    private void totalproductsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalproductsBtnActionPerformed
        new totalproducts().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_totalproductsBtnActionPerformed

    private void ordersBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ordersBtnActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ordersBtnActionPerformed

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
            java.util.logging.Logger.getLogger(lowstock.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(lowstock.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(lowstock.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(lowstock.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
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
                new lowstock().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton activitiesBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JButton ordersBtn;
    private javax.swing.JButton profile;
    private javax.swing.JButton totalordersBtn;
    private javax.swing.JButton totalproductsBtn;
    private javax.swing.JButton totalsalesBtn;
    // End of variables declaration//GEN-END:variables
}

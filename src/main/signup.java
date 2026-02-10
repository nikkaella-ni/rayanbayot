package main;

import users.home1;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;


public class signup extends javax.swing.JFrame {

    
    public signup() {
        initComponents();
        sppass.setEchoChar((char) 0);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        sppass = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();
        spemail = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        spusername = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        backhomepage = new javax.swing.JButton();
        loginBtn = new javax.swing.JToggleButton();
        signupBtn = new javax.swing.JToggleButton();

        jLabel5.setText("jLabel5");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(600, 500));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sppass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sppassMouseClicked(evt);
            }
        });
        sppass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sppassActionPerformed(evt);
            }
        });
        jPanel2.add(sppass, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 170, -1));

        jLabel1.setForeground(new java.awt.Color(204, 204, 204));
        jLabel1.setText("Password");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, -1, -1));

        spemail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                spemailActionPerformed(evt);
            }
        });
        jPanel2.add(spemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 170, -1));

        jLabel8.setForeground(new java.awt.Color(204, 204, 204));
        jLabel8.setText("Email");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, -1, -1));

        spusername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                spusernameActionPerformed(evt);
            }
        });
        jPanel2.add(spusername, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 170, -1));

        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Username");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, -1, -1));

        backhomepage.setForeground(new java.awt.Color(255, 255, 255));
        backhomepage.setText("Exit");
        backhomepage.setBorderPainted(false);
        backhomepage.setContentAreaFilled(false);
        backhomepage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backhomepageActionPerformed(evt);
            }
        });
        jPanel2.add(backhomepage, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, -1, -1));

        loginBtn.setText("Already have a account? Sign in");
        loginBtn.setContentAreaFilled(false);
        loginBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginBtnActionPerformed(evt);
            }
        });
        jPanel2.add(loginBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, -1, -1));

        signupBtn.setText("Sign Up");
        signupBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signupBtnActionPerformed(evt);
            }
        });
        jPanel2.add(signupBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 240, 110, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 310, 410));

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

    private void sppassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sppassActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sppassActionPerformed

    private void spemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_spemailActionPerformed
        
    }//GEN-LAST:event_spemailActionPerformed

    
    
    private boolean passwordVisible = false;
    
    
    private void signupBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signupBtnActionPerformed
         String username = spusername.getText().trim();
        String email = spemail.getText().trim();
        String pass = sppass.getText().trim();

        if (username.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        // 🔒 FIXED VALUES
        String role = "Customer";   // AUTO ROLE
        String status = "Pending";  // NEED ADMIN APPROVAL

        try {
            Connection db = config.config.connect();

            // CHECK DUPLICATE
            String checkSql = "SELECT 1 FROM users WHERE username=? OR email=?";
            PreparedStatement checkPst = db.prepareStatement(checkSql);
            checkPst.setString(1, username);
            checkPst.setString(2, email);
            ResultSet rs = checkPst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Username or Email already exists!");
                return;
            }

            // INSERT USER
            String insertSql =
                    "INSERT INTO users(username, email, password, role, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = db.prepareStatement(insertSql);
            pst.setString(1, username);
            pst.setString(2, email);
            pst.setString(3, pass);
            pst.setString(4, role);
            pst.setString(5, status);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Registration successful!\nPlease wait for admin approval.");

            rs.close();
            checkPst.close();
            pst.close();
            db.close();

            new login().setVisible(true);
            this.dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_signupBtnActionPerformed

    private void backhomepageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backhomepageActionPerformed
        homelanding home = new homelanding();     
        home.setVisible(true);
        home.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_backhomepageActionPerformed

    private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginBtnActionPerformed
        login loginBtn = new login();   
        loginBtn.setVisible(true);
        loginBtn.setLocationRelativeTo(null); 
        this.dispose();
    }//GEN-LAST:event_loginBtnActionPerformed

    private void sppassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sppassMouseClicked
       
    }//GEN-LAST:event_sppassMouseClicked

    private void spusernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_spusernameActionPerformed
        
    }//GEN-LAST:event_spusernameActionPerformed

    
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
            java.util.logging.Logger.getLogger(signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new signup().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backhomepage;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JToggleButton loginBtn;
    private javax.swing.JToggleButton signupBtn;
    private javax.swing.JTextField spemail;
    private javax.swing.JPasswordField sppass;
    private javax.swing.JTextField spusername;
    // End of variables declaration//GEN-END:variables
}

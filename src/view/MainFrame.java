/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import entity.Employee;
import entity.Manager;
import entity.Cashier;
import javax.swing.JFrame;

public class MainFrame extends javax.swing.JFrame {

    Employee currentUser;
    
    public MainFrame(Employee emp) {
        initComponents();
        this.currentUser = emp;
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);        
        applyRoleAccess();
    }
    public MainFrame() {
        initComponents();
    }
    
    private void applyRoleAccess() {

        if (currentUser instanceof Manager) {
            this.setTitle("Mixue System - Manager: " + currentUser.getFullName());
            
            
            miMenu.setEnabled(true);
            miMember.setEnabled(true);
            miEmployee.setEnabled(true);
            miPointOfSales.setEnabled(false);
//            mnTransaction.setVisible(false);
            
        } else if (currentUser instanceof Cashier) {
            this.setTitle("Mixue System - Cashier: " + currentUser.getFullName());
            
            
            miMenu.setEnabled(false);      
            miEmployee.setEnabled(false);  
            miMember.setEnabled(true); 
            miPointOfSales.setEnabled(true);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCheckBoxMenuItem1 = new javax.swing.JCheckBoxMenuItem();
        desktopPane = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        mnMaster = new javax.swing.JMenu();
        miMenu = new javax.swing.JMenuItem();
        miMember = new javax.swing.JMenuItem();
        miEmployee = new javax.swing.JMenuItem();
        mnTransaction = new javax.swing.JMenu();
        miPointOfSales = new javax.swing.JMenuItem();
        mnReport = new javax.swing.JMenu();
        miReportTrans = new javax.swing.JMenuItem();
        mnAccount = new javax.swing.JMenu();
        miLogout = new javax.swing.JMenuItem();

        jCheckBoxMenuItem1.setSelected(true);
        jCheckBoxMenuItem1.setText("jCheckBoxMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout desktopPaneLayout = new javax.swing.GroupLayout(desktopPane);
        desktopPane.setLayout(desktopPaneLayout);
        desktopPaneLayout.setHorizontalGroup(
            desktopPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 634, Short.MAX_VALUE)
        );
        desktopPaneLayout.setVerticalGroup(
            desktopPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 257, Short.MAX_VALUE)
        );

        jMenu1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/logo mixue oop.png"))); // NOI18N
        jMenuBar1.add(jMenu1);

        mnMaster.setBackground(new java.awt.Color(204, 0, 0));
        mnMaster.setText("Master");
        mnMaster.setFont(new java.awt.Font("Corbel", 1, 18)); // NOI18N

        miMenu.setText("Manage Menu");
        miMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miMenuActionPerformed(evt);
            }
        });
        mnMaster.add(miMenu);

        miMember.setText("Manage Member");
        miMember.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miMemberActionPerformed(evt);
            }
        });
        mnMaster.add(miMember);

        miEmployee.setText("Manage Employee");
        miEmployee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miEmployeeActionPerformed(evt);
            }
        });
        mnMaster.add(miEmployee);

        jMenuBar1.add(mnMaster);

        mnTransaction.setText("Transaction");
        mnTransaction.setFont(new java.awt.Font("Corbel", 1, 18)); // NOI18N

        miPointOfSales.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_K, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        miPointOfSales.setText("Point Of Sales");
        miPointOfSales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miPointOfSalesActionPerformed(evt);
            }
        });
        mnTransaction.add(miPointOfSales);

        jMenuBar1.add(mnTransaction);

        mnReport.setText("Report");
        mnReport.setFont(new java.awt.Font("Corbel", 1, 18)); // NOI18N

        miReportTrans.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_R, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        miReportTrans.setText("Report Trans");
        miReportTrans.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miReportTransActionPerformed(evt);
            }
        });
        mnReport.add(miReportTrans);

        jMenuBar1.add(mnReport);

        mnAccount.setText("Account");
        mnAccount.setFont(new java.awt.Font("Corbel", 1, 18)); // NOI18N

        miLogout.setText("Log Out");
        miLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miLogoutActionPerformed(evt);
            }
        });
        mnAccount.add(miLogout);

        jMenuBar1.add(mnAccount);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(desktopPane)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(desktopPane)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void miMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miMenuActionPerformed
        try {
        FormMenu form = new FormMenu();
        desktopPane.add(form);
        form.setVisible(true); 
        
    } catch (Exception e) {
        e.printStackTrace(); 
    }
    }//GEN-LAST:event_miMenuActionPerformed

    private void miReportTransActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miReportTransActionPerformed
    FormLaporan form = new FormLaporan();
    desktopPane.add(form);
    form.setSize(800, 600); 
    form.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_miReportTransActionPerformed

    private void miPointOfSalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miPointOfSalesActionPerformed
            try {
        if (currentUser == null) {
            System.out.println("Error: Current User is Null!");
            return;
        }

        FormTransaksi form = new FormTransaksi(currentUser);
        
        desktopPane.add(form);
        form.setSize(800, 600);
        form.setVisible(true);
        form.toFront();
        form.setSelected(true);
        
    } catch (Exception e) {
        e.printStackTrace();
    }        // TODO add your handling code here:
    }//GEN-LAST:event_miPointOfSalesActionPerformed

    private void miMemberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miMemberActionPerformed
    FormMember form = new FormMember();
    desktopPane.add(form);
    form.setSize(600, 400); 
    form.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_miMemberActionPerformed

    private void miEmployeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miEmployeeActionPerformed
    FormEmployee form = new FormEmployee();
    desktopPane.add(form);
    form.setSize(600, 450); 
    form.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_miEmployeeActionPerformed

    private void miLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miLogoutActionPerformed

    int jawaban = javax.swing.JOptionPane.showConfirmDialog(
            this, 
            "Apakah Anda yakin ingin Logout?", 
            "Konfirmasi Logout", 
            javax.swing.JOptionPane.YES_NO_OPTION
    );
    
 
    if (jawaban == javax.swing.JOptionPane.YES_OPTION) {

        this.dispose(); 
        

        new LoginFrame().setVisible(true);
    }        // TODO add your handling code here:
    }//GEN-LAST:event_miLogoutActionPerformed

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
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }
    


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JDesktopPane desktopPane;
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItem1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem miEmployee;
    private javax.swing.JMenuItem miLogout;
    private javax.swing.JMenuItem miMember;
    private javax.swing.JMenuItem miMenu;
    private javax.swing.JMenuItem miPointOfSales;
    private javax.swing.JMenuItem miReportTrans;
    private javax.swing.JMenu mnAccount;
    private javax.swing.JMenu mnMaster;
    private javax.swing.JMenu mnReport;
    private javax.swing.JMenu mnTransaction;
    // End of variables declaration//GEN-END:variables
}

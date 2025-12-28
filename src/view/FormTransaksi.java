
package view;

import entity.Menu;
import entity.Transaction;
import entity.Transaction.CartItem; // Import inner class tadi
import entity.Employee; // Kita butuh data user yang login
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class FormTransaksi extends javax.swing.JInternalFrame {

DefaultTableModel modelMenu;
    DefaultTableModel modelCart;
    
    Transaction currentTrans; 
    
    Employee currentUser; 

    public FormTransaksi(Employee emp) {
        this.currentUser = emp;
        // Instansiasi Object Transaction Baru
        this.currentTrans = new Transaction(); 
        
        initComponents();
        
        
        String[] judulMenu = {"ID", "Nama Menu", "Kategori", "Harga", "Stok"};
        modelMenu = new DefaultTableModel(judulMenu, 0);

        tblMenu.setModel(modelMenu);

        // Sembunyikan ID
        tblMenu.getColumnModel().getColumn(0).setMinWidth(0);
        tblMenu.getColumnModel().getColumn(0).setMaxWidth(0);
        tblMenu.getColumnModel().getColumn(0).setWidth(0);
        loadMenuTable();
        
        String[] judul = {"ID", "Nama Menu", "Harga", "Qty", "Subtotal"};
        modelCart = new DefaultTableModel(judul, 0);
        tblCart.setModel(modelCart);
        
        // Sembunyikan ID
        tblCart.getColumnModel().getColumn(0).setMinWidth(0);
        tblCart.getColumnModel().getColumn(0).setMaxWidth(0);
        tblCart.getColumnModel().getColumn(0).setWidth(0);
    }

       private void loadMenuTable() {
        modelMenu.setRowCount(0);
        List<Menu> list = Menu.getAll();
        for (Menu m : list) {
            modelMenu.addRow(new Object[]{m.getId(), m.getName(), m.getCategory(), m.getPrice(), m.getStock()});
        }
    }

        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblMenu = new javax.swing.JTable();
        txtQty = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnAddCart = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCart = new javax.swing.JTable();
        btnRemove = new javax.swing.JButton();
        lblTotal = new javax.swing.JLabel();
        txtBayar = new javax.swing.JTextField();
        lblKembalian = new javax.swing.JLabel();
        btnCheckout = new javax.swing.JButton();
        txtMemberId = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);

        tblMenu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblMenu);

        jLabel1.setText("Qty");

        btnAddCart.setText("Add");
        btnAddCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddCartActionPerformed(evt);
            }
        });

        tblCart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblCart);

        btnRemove.setText("Delete Item");
        btnRemove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveActionPerformed(evt);
            }
        });

        lblTotal.setText("Rp. 0");

        txtBayar.setText("Nominal dibayarkan");
        txtBayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBayarActionPerformed(evt);
            }
        });
        txtBayar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBayarKeyReleased(evt);
            }
        });

        lblKembalian.setText("Kembalian: Rp.0");

        btnCheckout.setText("Bayar");
        btnCheckout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckoutActionPerformed(evt);
            }
        });
        btnCheckout.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                btnCheckoutKeyReleased(evt);
            }
        });

        txtMemberId.setText("0");
        txtMemberId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMemberIdActionPerformed(evt);
            }
        });

        jLabel2.setText("Member ID/HP");

        jLabel3.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel3.setText("KERANJANG");

        jLabel4.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel4.setText("MENU");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 381, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(31, 31, 31)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(btnAddCart, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnRemove, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(155, 155, 155)
                        .addComponent(jLabel4)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtBayar)
                        .addComponent(txtMemberId, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnCheckout)
                            .addComponent(lblKembalian)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotal)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(116, 116, 116)
                        .addComponent(jLabel3)))
                .addGap(0, 108, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnAddCart)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnRemove)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMemberId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblKembalian)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnCheckout)
                        .addContainerGap(25, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddCartActionPerformed
        int row = tblMenu.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih menu dulu!");
            return;
        }
        
        try {

            int id = Integer.parseInt(tblMenu.getValueAt(row, 0).toString());
            String nama = tblMenu.getValueAt(row, 1).toString();
            double harga = Double.parseDouble(tblMenu.getValueAt(row, 3).toString());

            int currentStock = Integer.parseInt(tblMenu.getValueAt(row, 4).toString());
            

            if (txtQty.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Isi jumlah (Qty) dulu!");
                return;
            }
            int qty = Integer.parseInt(txtQty.getText());


            if (qty <= 0) {
                JOptionPane.showMessageDialog(this, "Qty minimal 1");
                return; 
            }
            
            if (qty > currentStock) {
                JOptionPane.showMessageDialog(this, "Stok tidak cukup! Sisa: " + currentStock);
                return; 
            }
            

            currentTrans.addItem(id, nama, harga, qty);
            

            updateCartTable();
            txtQty.setText("1");
            updateCartTable();
            txtQty.setText("1");
        } 
        catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error input data");
        } 
    }//GEN-LAST:event_btnAddCartActionPerformed

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed

        if (currentTrans.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang Kosong!");
            return;
        }
        
        try {
            double bayar = Double.parseDouble(txtBayar.getText());
            double total = currentTrans.getTotal();
            
           
            int realMemberId = 0;
            String inputMember = txtMemberId.getText();
            
            if (!inputMember.isEmpty()) {
                realMemberId = entity.Customer.cariMember(inputMember);
                
                if (realMemberId == 0) {
                    int confirm = JOptionPane.showConfirmDialog(this, 
                        "Member dengan ID/HP '" + inputMember + "' tidak ditemukan!\nLanjut sebagai Guest (Tanpa Poin)?",
                        "Member Tidak Ada", JOptionPane.YES_NO_OPTION);
                        
                    if (confirm == JOptionPane.NO_OPTION) {
                        return; // Batalkan transaksi jika kasir ingin memperbaiki input
                    }
                }
            }
            
            // 3. Cek Uang Pembayaran
            if (bayar < total) {
                JOptionPane.showMessageDialog(this, "Uang Kurang!");
                return;
            }
            
            // 4. SIMPAN TRANSAKSI (Hanya dipanggil SEKALI disini)
            boolean success = currentTrans.save(currentUser.getId(), realMemberId, bayar);
            
            if (success) {
                String msg = "Transaksi Sukses!";
                
                // Info Poin (Pakai realMemberId yang sudah dicari tadi)
                if (realMemberId > 0) {
                    int poin = (int) (total / 10000);
                    msg += "\nMember dapat " + poin + " Poin!";
                }
                
                // Hitung Kembalian
                double kembalian = bayar - total;
                msg += "\nKembalian: Rp " + String.format("%,.0f", kembalian);
                
                JOptionPane.showMessageDialog(this, msg);

                // 5. Reset Form dan Tabel
                currentTrans.clear();
                updateCartTable();
                
                txtBayar.setText("");
                txtMemberId.setText(""); 
                lblKembalian.setText("Kembalian: Rp.0");
                
                loadMenuTable(); // Refresh stok menu di tabel kiri
                
            } else {
                JOptionPane.showMessageDialog(this, "Gagal Simpan Database");
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Input pembayaran salah (harus angka)");
        }
    }//GEN-LAST:event_btnCheckoutActionPerformed

    private void txtBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBayarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBayarActionPerformed

    private void txtMemberIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMemberIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMemberIdActionPerformed

    private void btnRemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveActionPerformed

        int row = tblCart.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih item yang mau dihapus dulu!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
                "Yakin hapus item ini?", 
                "Hapus Item", 
                JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {

            currentTrans.removeItem(row);

            updateCartTable();
        }
    }//GEN-LAST:event_btnRemoveActionPerformed

    private void btnCheckoutKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCheckoutKeyReleased

    }//GEN-LAST:event_btnCheckoutKeyReleased

    private void txtBayarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBayarKeyReleased
        try {

            String input = txtBayar.getText();
            if (input.isEmpty()) {
                lblKembalian.setText("Kembalian: Rp.0");
                return;
            }
            

            double bayar = Double.parseDouble(input);
            double total = currentTrans.getTotal();
            double kembalian = bayar - total;
            

            lblKembalian.setText("Kembalian: Rp " + String.format("%,.0f", kembalian));
            

            if (kembalian < 0) {
                lblKembalian.setForeground(java.awt.Color.RED);
            } else {
                lblKembalian.setForeground(java.awt.Color.BLACK);
            }
            
        } catch (NumberFormatException e) {
            lblKembalian.setText("Kembalian: -"); 
        }
    }//GEN-LAST:event_txtBayarKeyReleased



    private void updateCartTable() {
        modelCart.setRowCount(0); 
        

        for (Transaction.CartItem item : currentTrans.getItems()) {
            modelCart.addRow(new Object[]{
                item.menuId,
                item.menuName,
                item.price,
                item.qty,
                item.getSubtotal()
            });
        }
        

        lblTotal.setText("Rp " + String.format("%.0f", currentTrans.getTotal()));
    }
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddCart;
    private javax.swing.JButton btnCheckout;
    private javax.swing.JButton btnRemove;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblKembalian;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JTable tblCart;
    private javax.swing.JTable tblMenu;
    private javax.swing.JTextField txtBayar;
    private javax.swing.JTextField txtMemberId;
    private javax.swing.JTextField txtQty;
    // End of variables declaration//GEN-END:variables
}

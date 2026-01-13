/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frame;
import configdb.tbl_pembayaran; 
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultComboBoxModel; 
import javax.swing.table.DefaultTableModel;




public class framepembayaran extends javax.swing.JFrame {

   private tbl_pembayaran objekPembayaran;

public framepembayaran() {
    initComponents();
    this.setLocationRelativeTo(null);

    objekPembayaran = new tbl_pembayaran(); // ✅ BUAT DULU

    loadReservasi();  // ✅ BARU DIPAKAI
    loadStatus();
    tampilkanData();
}


    private void tampilkanData() {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID Pembayaran");
    model.addColumn("ID Reservasi");
    model.addColumn("Total Bayar");
    model.addColumn("Tanggal Bayar");
    model.addColumn("Status");

    try {
        ResultSet rs = objekPembayaran.getDataPembayaran();
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_pembayaran"),
                rs.getString("id_reservasi"),
                rs.getString("total_bayar"),
                rs.getString("tanggal_bayar"),
                rs.getString("status")
            });
        }
        tblPembayaran.setModel(model);
        tblPembayaran.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblPembayaran.getSelectedRow();
        if (row >= 0) {
            txtIdPembayaran.setText(tblPembayaran.getValueAt(row, 0).toString());
            cmbIdReservasi.setSelectedItem(tblPembayaran.getValueAt(row, 1).toString());
            txtTotalBayar.setText(tblPembayaran.getValueAt(row, 2).toString());
            txtTanggalBayar.setText(tblPembayaran.getValueAt(row, 3).toString());
            cmbStatus.setSelectedItem(tblPembayaran.getValueAt(row, 4).toString());
        }
    }
});

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal menampilkan data: " + e.getMessage());
    }
}
    private void tampilDataPembayaranCari(String keyword) {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID Pembayaran");
    model.addColumn("ID Reservasi");
    model.addColumn("Total Bayar");
    model.addColumn("Tanggal Bayar");

    try {
        ResultSet rs = objekPembayaran.cariPembayaran(keyword);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_pembayaran"),
                rs.getString("id_reservasi"),
                rs.getInt("total_bayar"),
                rs.getDate("tanggal_bayar")
            });
        }

        tblPembayaran.setModel(model);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Gagal menampilkan data pembayaran: " + e.getMessage());
    }
}


    // ...
    // =========================================================
    // METHOD 1: MENGISI JCOMBOBOX RESERVASI (FK)
    // =========================================================
    private void loadReservasi() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        try {
            // Mengambil ID Reservasi dan Nama Tamu dari DAO
            java.sql.ResultSet rs = objekPembayaran.getReservasidata();
            model.addElement("-- Pilih Reservasi --"); 
            while (rs.next()) {
                String idReservasi = rs.getString("id_reservasi");
                String namaTamu = rs.getString("nama_tamu");
                model.addElement(idReservasi + " - " + namaTamu); 
            }
            cmbIdReservasi.setModel(model); 
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data reservasi: " + e.getMessage());
        }
    }
    
    // =========================================================
    // METHOD 2: MENGISI JCOMBOBOX STATUS PEMBAYARAN
    // =========================================================
    private void loadStatus() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("-- Pilih Status --"); 
        model.addElement("Lunas"); 
        model.addElement("Belum Lunas"); 
        cmbStatus.setModel(model); 
    }
    
    // =========================================================
    // METHOD 3: MENGAMBIL ID RESERVASI DARI JCOMBOBOX YANG TERPILIH
    // =========================================================
    private String getSelectedReservasiId() {
        String selectedItem = (String) cmbIdReservasi.getSelectedItem();
        if (selectedItem != null && selectedItem.contains(" - ")) {
            return selectedItem.split(" - ")[0]; // Mengambil ID Reservasi
        }
        return null; 
    }



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtIdPembayaran = new javax.swing.JTextField();
        cmbIdReservasi = new javax.swing.JComboBox<>();
        txtTotalBayar = new javax.swing.JTextField();
        txtTanggalBayar = new javax.swing.JTextField();
        cmbStatus = new javax.swing.JComboBox<>();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPembayaran = new javax.swing.JTable();
        txtCari = new javax.swing.JTextField();
        btnLaporan = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Id Pembayaran");

        jLabel2.setText("Id Reservasi");

        jLabel3.setText("Total bayar");

        jLabel4.setText("Tanggal Bayar");

        jLabel5.setText("Status Pembayaran");

        txtTanggalBayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTanggalBayarActionPerformed(evt);
            }
        });

        cmbStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbStatusActionPerformed(evt);
            }
        });

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Tabel Pembayaran");

        tblPembayaran.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Id Pembayaran", "Id Reservasi", "Total Bayar", "Tanggal Bayar", "Status Pembayaran"
            }
        ));
        jScrollPane1.setViewportView(tblPembayaran);

        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariActionPerformed(evt);
            }
        });
        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCariKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCariKeyReleased(evt);
            }
        });

        btnLaporan.setText("Cetak Laporan");
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        jButton1.setText("Cari");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 533, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(82, 82, 82)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtIdPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTanggalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbIdReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(87, 87, 87)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnTambah)
                            .addComponent(btnUbah)
                            .addComponent(btnHapus)
                            .addComponent(btnLaporan)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(95, 95, 95)
                        .addComponent(jButton1)
                        .addGap(18, 18, 18)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(27, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtIdPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTambah))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbIdReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUbah))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHapus))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtTanggalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLaporan))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        // TODO add your handling code here:
        String idpembayaran = txtIdPembayaran.getText();
    String idreservasi = getSelectedReservasiId(); 
    String tanggal = txtTanggalBayar.getText();
    String status = cmbStatus.getSelectedItem().toString();
    tampilkanData();

    int total = 0;
    try {
        // Konversi Total Bayar ke int
        total = Integer.parseInt(txtTotalBayar.getText());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Total Bayar harus berupa angka bulat!");
        return;
    }

    if (idpembayaran.isEmpty() || idreservasi == null || idreservasi.contains("-- Pilih Reservasi --") || tanggal.isEmpty() || status.contains("-- Pilih Status --")) {
        JOptionPane.showMessageDialog(this, "Semua field wajib diisi!");
        return;
    }
    
    // Panggil method SimpanAnggota dari DAO
    objekPembayaran.SimpanAnggota(idpembayaran, idreservasi, total, tanggal, status);
    
    // Kosongkan fields dan reset dropdown
    txtIdPembayaran.setText("");
    txtTotalBayar.setText("");
    txtTanggalBayar.setText("");
    cmbIdReservasi.setSelectedIndex(0); 
    cmbStatus.setSelectedIndex(0);
        
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        // TODO add your handling code here:
        String idpembayaran = txtIdPembayaran.getText();
    String idreservasi = getSelectedReservasiId(); 
    String tanggal = txtTanggalBayar.getText();
    String status = cmbStatus.getSelectedItem().toString();
       tampilkanData(); 
    
    int total = 0;
    try {
        // Konversi Total Bayar ke int
        total = Integer.parseInt(txtTotalBayar.getText());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Total Bayar harus berupa angka bulat!");
        return;
    }
    
    if (idpembayaran.isEmpty() || idreservasi == null || idreservasi.contains("-- Pilih Reservasi --")) {
        JOptionPane.showMessageDialog(this, "Masukkan ID Pembayaran yang akan diubah dan pilih Reservasi!");
        return;
    }
    
    // Panggil method ubahAnggota dari DAO
    objekPembayaran.ubahAnggota(idpembayaran, idreservasi, total, tanggal, status);
    
    // Opsional: Kosongkan fields
    // txtIdPembayaran.setText("");
    // ...
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // TODO add your handling code here:
        String idpembayaran = txtIdPembayaran.getText();
    if (idpembayaran.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Masukkan ID Pembayaran yang akan dihapus!");
        return;
    }

    int konfirmasi = JOptionPane.showConfirmDialog(this, "Yakin hapus data ID Pembayaran " + idpembayaran + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
    
    if (konfirmasi == JOptionPane.YES_OPTION) {
         // Panggil method hapusAnggota01 dari DAO
         objekPembayaran.hapusAnggota01(idpembayaran);
         
         // Kosongkan fields
         txtIdPembayaran.setText("");
         txtTotalBayar.setText("");
         txtTanggalBayar.setText("");
         cmbIdReservasi.setSelectedIndex(0); 
         cmbStatus.setSelectedIndex(0); 
         tampilkanData();
    }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void cmbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbStatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbStatusActionPerformed

    private void txtTanggalBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTanggalBayarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTanggalBayarActionPerformed

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariActionPerformed

    private void txtCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCariKeyPressed
        // TODO add your handling code here:
       

         
    }//GEN-LAST:event_txtCariKeyPressed

    private void txtCariKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCariKeyReleased
        // TODO add your handling code here:
   
    }//GEN-LAST:event_txtCariKeyReleased

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        // TODO add your handling code here:
                                                  
    objekPembayaran.cetakLaporan(
        "src/laporan/laporanpembayaran.jrxml",
        "SELECT * FROM pembayaran"
    );

    }//GEN-LAST:event_btnLaporanActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
      String keyword = txtCari.getText();

    if (keyword.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Masukkan kata kunci pencarian!");
        return;
    }

    tampilDataPembayaranCari(keyword);

    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(framepembayaran.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(framepembayaran.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(framepembayaran.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(framepembayaran.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new framepembayaran().setVisible(true);
}
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbIdReservasi;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPembayaran;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtIdPembayaran;
    private javax.swing.JTextField txtTanggalBayar;
    private javax.swing.JTextField txtTotalBayar;
    // End of variables declaration//GEN-END:variables
}


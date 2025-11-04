package configdb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;

public class tbl_pembayaran {

    // Hapus method statis/generated: public static void btnUbah(...)

    private final String namadb = "pbo2_2310010286"; // Sesuai dengan database Anda
    private final String url = "jdbc:mysql://localhost:3306/" + namadb;
    private final String username = "root";
    private final String password = "";
    private Connection koneksi;
    
    // Variabel untuk menyimpan data sementara
    public String VAR_idpembayaran = null;
    public String VAR_idreservasi = null;
    // NOTE: Kolom di DB Anda: total_bayar, tanggal_bayar, status.
    // Sesuaikan VARs untuk mencegah konflik:
    public String VAR_tanggalbayar = null; // Disesuaikan dari tanggal_pembayaran
    public Double VAR_totalbayar = null;   // Disesuaikan dari jumlahBayar
    public String VAR_status = null;       // Disesuaikan dari metodePembayaran
    public boolean validasi = false;
    
    // Konstruktor koneksi database
    public tbl_pembayaran(){
        try {
            Driver mysqlDriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqlDriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil terkoneksi ke database.");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + error.getMessage());
        }
    }
    
    // -------------------------------------------------------------------
    // METHOD UNTUK JCOMBOBOX (GET RESERVASI DATA)
    // -------------------------------------------------------------------
    public ResultSet getReservasidata() throws SQLException {
        // Mengambil ID Reservasi dan Nama Tamu (dari tabel tamu)
        String sql = "SELECT r.id_reservasi, t.nama_tamu FROM tbl_reservasi r JOIN tamu t ON r.id_tamu = t.id_tamu ORDER BY r.id_reservasi";
        return koneksi.createStatement().executeQuery(sql);
    }
    
    // -------------------------------------------------------------------
    // METHOD UNTUK JTABLE (GET ALL DATA)
    // -------------------------------------------------------------------
    public ResultSet getDataPembayaran() {
        ResultSet rs = null;
        try {
            // NOTE: Perlu JOIN jika ingin menampilkan Nama Tamu/Kamar. Jika tidak, cukup SELECT * FROM pembayaran.
            String sql = "SELECT * FROM pembayaran"; 
            Statement perintah = koneksi.createStatement();
            rs = perintah.executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengambil data pembayaran: " + e.getMessage());
        }
        return rs;
    }

    // -------------------------------------------------------------------
    // 1. SIMPAN PEMBAYARAN (CREATE) - Menggunakan SimpanAnggota
    // Menggunakan parameter int total (dari SimpanAnggota lama)
    // -------------------------------------------------------------------
    public void SimpanAnggota(String idPembayaran, String idReservasi, int total, String tanggal, String status) {
        try {
            // Cek apakah id_pembayaran sudah ada
            String cek = "SELECT * FROM pembayaran WHERE id_pembayaran='"+idPembayaran+"'";
            Statement check = koneksi.createStatement();
            ResultSet data = check.executeQuery(cek);
            
            if(data.next()){
                JOptionPane.showMessageDialog(null, "ID Pembayaran sudah terdaftar!");
                this.validasi = true;
            } else {
                this.validasi = false;
                // NOTE: Kolom di DB Anda: total_bayar, tanggal_bayar. Sesuaikan method lama
                String sql = "INSERT INTO pembayaran (id_pembayaran, id_reservasi, total_bayar, tanggal_bayar, status) "
                            + "VALUES (?, ?, ?, ?, ?)";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setString(1, idPembayaran);
                perintah.setString(2, idReservasi);
                perintah.setInt(3, total);
                perintah.setString(4, tanggal);
                perintah.setString(5, status); // Menggunakan status untuk metode pembayaran
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat simpan: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // -------------------------------------------------------------------
    // 2. UBAH PEMBAYARAN (UPDATE) - Menggunakan ubahAnggota
    // -------------------------------------------------------------------
    public void ubahAnggota(String idPembayaran, String idReservasi, int total, String tanggal, String status){
        try {
            // NOTE: Kolom di DB Anda: total_bayar, tanggal_bayar, status.
            String sql = "UPDATE pembayaran SET id_reservasi=?, total_bayar=?, tanggal_bayar=?, status=? "
                        + "WHERE id_pembayaran=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, idReservasi);
            perintah.setInt(2, total);
            perintah.setString(3, tanggal);
            perintah.setString(4, status);
            perintah.setString(5, idPembayaran);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat ubah: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // -------------------------------------------------------------------
    // 3. HAPUS PEMBAYARAN (DELETE) - Menirukan hapusAnggota01
    // -------------------------------------------------------------------
    public void hapusAnggota01(String idPembayaran){
        try {
            String sql = "DELETE FROM pembayaran WHERE id_pembayaran=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, idPembayaran);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat hapus: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // NOTE: Method lama yang tumpang tindih sudah dihapus dan digantikan oleh SimpanAnggota/ubahAnggota di atas.

    public void tampilDataPembayaran(JTable tblPembayaran, String cari) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
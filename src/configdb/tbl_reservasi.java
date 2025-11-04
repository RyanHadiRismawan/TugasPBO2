package configdb;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class tbl_reservasi {
    private String namadb = "pbo2_2310010286";
    private String url = "jdbc:mysql://localhost:3306/" + namadb;
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    
    // Variabel untuk menyimpan data sementara
    public String VAR_idreservasi = null;
    public String VAR_idtamu = null;
    public String VAR_idkamar = null;
    public String VAR_tanggalcheckin = null;
    public String VAR_tanggalcheckout = null;
    public Integer VAR_totalhari = null;
    public boolean validasi = false;
    private String tanggal_checkin;
    private String tanggal_checkout;
    
    // Konstruktor koneksi database
    public tbl_reservasi(){
        try {
            Driver mysqlDriver = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(mysqlDriver);
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil terkoneksi ke database.");
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + error.getMessage());
        }
    }

    // Menyimpan data baru
    public void simpanReservasi(String idReservasi, String idTamu, String idKamar, String tglCheckin, String tglCheckout, Integer totalHari){
        try {
            // Cek apakah id_reservasi sudah ada
            String cek = "SELECT * FROM tbl_reservasi WHERE id_reservasi='"+idReservasi+"'";
            Statement check = koneksi.createStatement();
            ResultSet data = check.executeQuery(cek);
            
            if(data.next()){
                JOptionPane.showMessageDialog(null, "ID Reservasi sudah terdaftar!");
                this.validasi = true;
            } else {
                this.validasi = false;
                String sql = "INSERT INTO tbl_reservasi (id_reservasi, id_tamu, id_kamar, tanggal_checkin, tanggal_checkout, total_hari) "
                           + "VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setString(1, idReservasi);
                perintah.setString(2, idTamu);
                perintah.setString(3, idKamar);
                perintah.setString(4, tanggal_checkin);
                perintah.setString(5, tanggal_checkout);
                perintah.setInt(6, totalHari);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Mengubah data reservasi
    public void ubahReservasi(String idReservasi, String idTamu, String idKamar, String tglCheckin, String tglCheckout, Integer totalHari){
        try {
            String sql = "UPDATE tbl_reservasi SET id_tamu=?, id_kamar=?, tanggal_checkin=?, tanggal_checkout=?, total_hari=? "
                       + "WHERE id_reservasi=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, idTamu);
            perintah.setString(2, idKamar);
            perintah.setString(3, tglCheckin);
            perintah.setString(4, tglCheckout);
            perintah.setInt(5, totalHari);
            perintah.setString(6, idReservasi);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat ubah: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Menghapus data reservasi
    public void hapusReservasi(String idReservasi){
        try {
            String sql = "DELETE FROM tbl_reservasi WHERE id_reservasi=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, idReservasi);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat hapus: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Menampilkan semua data
    public ResultSet getDataReservasi() {
        ResultSet rs = null;
        try {
            String sql = "SELECT * FROM tbl_reservasi";
            Statement perintah = koneksi.createStatement();
            rs = perintah.executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengambil data reservasi: " + e.getMessage());
        }
        return rs;
    }

    public void HapusReservasi(String idReservasi) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

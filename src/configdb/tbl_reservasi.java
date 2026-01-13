package configdb;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.io.File;
import java.util.Set;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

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
    public tbl_reservasi() {
    try {
        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
        this.koneksi = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/pbo2_2310010286",
            "root",
            ""
        );
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}


    // Menyimpan data baru
    public void simpanReservasi(String idReservasi, String idTamu, String idKamar, String tglCheckin, String tglCheckout, Integer totalHari){
        try {
            // Cek apakah id_reservasi sudah ada
            String cek = "SELECT * FROM reservasi WHERE id_reservasi='"+idReservasi+"'";
            Statement check = koneksi.createStatement();
            ResultSet data = check.executeQuery(cek);
            
            if(data.next()){
                JOptionPane.showMessageDialog(null, "ID Reservasi sudah terdaftar!");
                this.validasi = true;
            } else {
                this.validasi = false;
                String sql = "INSERT INTO reservasi (id_reservasi, id_tamu, id_kamar, tanggal_checkin, tanggal_checkout, total_hari) "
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
            String sql = "UPDATE reservasi SET id_tamu=?, id_kamar=?, tanggal_checkin=?, tanggal_checkout=?, total_hari=? "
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
            String sql = "DELETE FROM reservasi WHERE id_reservasi=?";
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
        String sql = "SELECT * FROM reservasi";
        Statement st = koneksi.createStatement();
        rs = st.executeQuery(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null,
            "Gagal mengambil data reservasi: " + e.getMessage());
    }
    return rs;
}

    
    

    
    public ResultSet cariReservasi(String keyword) {
    ResultSet rs = null;
    try {
        String sql = "SELECT * FROM reservasi WHERE "
                   + "id_reservasi LIKE ? OR "
                   + "id_tamu LIKE ? OR "
                   + "id_kamar LIKE ?";

        PreparedStatement ps = koneksi.prepareStatement(sql);
        String key = "%" + keyword + "%";

        ps.setString(1, key);
        ps.setString(2, key);
        ps.setString(3, key);

        rs = ps.executeQuery();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null,
            "Gagal mencari data reservasi: " + e.getMessage());
    }
    return rs;
}



    public void HapusReservasi(String idReservasi) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public void cetakLaporan(String fileLaporan, String SQL){
        try {
            File file = new File(fileLaporan);
            JasperDesign jasDes = JRXmlLoader.load(file);
            JRDesignQuery query = new JRDesignQuery();
            query.setText(SQL);
            jasDes.setQuery(query);
            JasperReport jr = JasperCompileManager.compileReport(jasDes);
            JasperPrint jp = JasperFillManager.fillReport(jr, null, this.koneksi);
            JasperViewer.viewReport(jp);
            
        } catch (Exception e) {
        }
    }
}

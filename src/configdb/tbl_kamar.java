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

public class tbl_kamar {

    private final String namadb = "pbo2_2310010286"; // Sesuai dengan database Anda
    private final String url = "jdbc:mysql://localhost:3306/" + namadb;
    private final String username = "root";
    private final String password = "";
    private Connection koneksi;
    
    // Variabel untuk menyimpan data sementara
    public String VAR_idkamar = null;
    public String VAR_tipekamar = null;
    public Integer VAR_harga = null; // Tipe Integer untuk harga_per_malam
    public String VAR_status = null;
    public boolean validasi = false;
    
    // Konstruktor koneksi database
   public tbl_kamar() {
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

    
    // METHOD UNTUK JTABLE (GET ALL DATA)
    public ResultSet getDataKamar() {
        ResultSet rs = null;
        try {
            String sql = "SELECT id_kamar, tipe_kamar, harga_per_malam, status FROM kamar";
            Statement perintah = koneksi.createStatement();
            rs = perintah.executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengambil data kamar: " + e.getMessage());
        }
        return rs;
    }
    
    public ResultSet cariDataKamar(String keyword) {
    ResultSet rs = null;
    try {
        String sql = "SELECT id_kamar, tipe_kamar, harga_per_malam, status FROM kamar "
                   + "WHERE id_kamar LIKE '%" + keyword + "%' "
                   + "OR tipe_kamar LIKE '%" + keyword + "%' "
                   + "OR status LIKE '%" + keyword + "%'";

        Statement perintah = koneksi.createStatement();
        rs = perintah.executeQuery(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal cari data kamar: " + e.getMessage());
    }
    return rs;
}

    // -------------------------------------------------------------------
    // 1. SIMPAN KAMAR (CREATE) - Menggunakan SimpanAnggota
    // -------------------------------------------------------------------
    public void SimpanAnggota(String idkamar, String tipe, int harga, String status) {
        try {
            // Cek apakah id_kamar sudah ada
            String cek = "SELECT * FROM kamar WHERE id_kamar='"+idkamar+"'";
            Statement check = koneksi.createStatement();
            ResultSet data = check.executeQuery(cek);
            
            if(data.next()){
                JOptionPane.showMessageDialog(null, "ID Kamar sudah terdaftar!");
                this.validasi = true;
            } else {
                this.validasi = false;
                // Query INSERT
                String sql = "INSERT INTO kamar (id_kamar, tipe_kamar, harga_per_malam, status) "
                            + "VALUES (?, ?, ?, ?)";
                PreparedStatement perintah = koneksi.prepareStatement(sql);
                perintah.setString(1, idkamar);
                perintah.setString(2, tipe);
                perintah.setInt(3, harga); // int
                perintah.setString(4, status);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data Kamar berhasil disimpan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat simpan: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // -------------------------------------------------------------------
    // 2. UBAH KAMAR (UPDATE) - Menggunakan ubahAnggota
    // -------------------------------------------------------------------
    public void ubahAnggota(String idkamar, String tipe, int harga, String status){
        try {
            String sql = "UPDATE kamar SET tipe_kamar=?, harga_per_malam=?, status=? WHERE id_kamar=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, tipe);
            perintah.setInt(2, harga);
            perintah.setString(3, status);
            perintah.setString(4, idkamar);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Kamar berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat ubah: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // -------------------------------------------------------------------
    // 3. HAPUS KAMAR (DELETE) - Menirukan hapusAnggota01
    // -------------------------------------------------------------------
    public void hapusAnggota01(String idkamar){
        try {
            String sql = "DELETE FROM kamar WHERE id_kamar=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, idkamar);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Kamar berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat hapus: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void cetakLaporanKamar(String fileLaporan, String sql) {
    try {
        File file = new File(fileLaporan);
        JasperDesign jasDes = JRXmlLoader.load(file);

        // Set query laporan
        JRDesignQuery query = new JRDesignQuery();
        query.setText(sql);
        jasDes.setQuery(query);

        // Compile & tampilkan laporan
        JasperReport jr = JasperCompileManager.compileReport(jasDes);
        JasperPrint jp = JasperFillManager.fillReport(jr, null, koneksi);
        JasperViewer.viewReport(jp, false);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Gagal mencetak laporan kamar: " + e.getMessage());
        e.printStackTrace();
    }
}

    
}
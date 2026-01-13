/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
/**
 *
 * @author USER
 */
public class tbl_ttamu {
    private String namadb = "pbo2_2310010286";
    private String url = "jdbc:mysql://localhost:3306/" + namadb;
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    public String VAR_ID_TAMU = null;
    public String VAR_NAMA_TAMU = null;
    public String VAR_NO_HP = null;
    public String VAR_ALAMAT = null;
    public boolean validasi = false;
    
    public tbl_ttamu() {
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

    
    public void SimpanTamu(String idTamu, String nama, String noHp, String alamat) {
        try {
            String cekPrimary = "SELECT * FROM tamu WHERE id_tamu = '" + idTamu + "'";
            Statement check = koneksi.createStatement();
            ResultSet data = check.executeQuery(cekPrimary);

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "ID tamu sudah terdaftar!");
                this.VAR_ID_TAMU = data.getString("id_tamu");
                this.VAR_NAMA_TAMU = data.getString("nama_tamu");
                this.VAR_NO_HP = data.getString("no_hp");
                this.VAR_ALAMAT = data.getString("alamat");
                this.validasi = true;
            } else {
                this.validasi = false;
                String sql = "INSERT INTO tamu (id_tamu, nama_tamu, no_hp, alamat) "
                           + "VALUES ('" + idTamu + "', '" + nama + "', '" + noHp + "', '" + alamat + "')";
                Statement perintah = koneksi.createStatement();
                perintah.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Data tamu berhasil disimpan!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menyimpan: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void UbahTamu(String idTamu, String nama, String noHp, String alamat) {
        try {
            String sql = "UPDATE tamu SET nama_tamu=?, no_hp=?, alamat=? WHERE id_tamu=?";
            PreparedStatement perintah = koneksi.prepareStatement(sql);
            perintah.setString(1, nama);
            perintah.setString(2, noHp);
            perintah.setString(3, alamat);
            perintah.setString(4, idTamu);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data tamu berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat mengubah: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void HapusTamu(String idTamu) {
        try {
            String sql = "DELETE FROM tamu WHERE id_tamu='" + idTamu + "'";
            Statement perintah = koneksi.createStatement();
            perintah.execute(sql);
            JOptionPane.showMessageDialog(null, "Data tamu berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat menghapus: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public ResultSet cariTamu(String keyword) {
    ResultSet rs = null;
    try {
        String sql = "SELECT * FROM tamu WHERE "
                   + "id_tamu LIKE ? OR "
                   + "nama_tamu LIKE ? OR "
                   + "no_hp LIKE ? OR "
                   + "alamat LIKE ?";

        PreparedStatement ps = koneksi.prepareStatement(sql);
        String key = "%" + keyword + "%";

        ps.setString(1, key);
        ps.setString(2, key);
        ps.setString(3, key);
        ps.setString(4, key);

        rs = ps.executeQuery();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mencari data tamu: " + e.getMessage());
    }
    return rs;
}

    
    public ResultSet getDataTamu() {
    ResultSet rs = null;
    try {
        String sql = "SELECT id_tamu, nama_tamu FROM tamu";
        Statement perintah = koneksi.createStatement();
        rs = perintah.executeQuery(sql);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal mengambil data petugas: " + e.getMessage());
    }
        return rs;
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


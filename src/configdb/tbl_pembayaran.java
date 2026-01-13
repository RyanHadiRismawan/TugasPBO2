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
import javax.swing.table.DefaultTableModel;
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

public class tbl_pembayaran {
    
    private Connection koneksi;

    // Hapus method statis/generated: public static void btnUbah(...)

    private final String namadb = "pbo2_2310010286"; // Sesuai dengan database Anda
    private final String url = "jdbc:mysql://localhost:3306/" + namadb;
    private final String username = "root";
    private final String password = "";
    
    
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
  public tbl_pembayaran() {
    try {
        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
        this.koneksi = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/pbo2_2310010286",
            "root",
            ""
        );
        System.out.println("Koneksi pembayaran berhasil");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null,
            "Koneksi database gagal: " + e.getMessage());
    }
}


    
    // -------------------------------------------------------------------
    // METHOD UNTUK JCOMBOBOX (GET RESERVASI DATA)
    // -------------------------------------------------------------------
   public ResultSet getReservasidata() {
    ResultSet rs = null;
    try {
        String sql = 
            "SELECT r.id_reservasi, t.nama_tamu " +
            "FROM reservasi r " +
            "JOIN tamu t ON r.id_tamu = t.id_tamu";

        Statement st = koneksi.createStatement();
        rs = st.executeQuery(sql);

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null,
            "Gagal mengambil data reservasi: " + e.getMessage());
    }
    return rs;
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
    
    public ResultSet cariPembayaran(String keyword) {
    ResultSet rs = null;
    try {
        String sql = "SELECT * FROM pembayaran WHERE "
                   + "id_pembayaran LIKE ? OR "
                   + "id_reservasi LIKE ? OR "
                   + "total_bayar LIKE ? OR "
                   + "tanggal_bayar LIKE ?";

        PreparedStatement ps = koneksi.prepareStatement(sql);
        String key = "%" + keyword + "%";

        ps.setString(1, key);
        ps.setString(2, key);
        ps.setString(3, key);
        ps.setString(4, key);

        rs = ps.executeQuery();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, 
            "Gagal mencari data pembayaran: " + e.getMessage());
    }
    return rs;
}

    
   public void tampilDataPembayaran(JTable tblPembayaran, String keyword) {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID Pembayaran");
    model.addColumn("ID Reservasi");
    model.addColumn("Total Bayar");
    model.addColumn("Tanggal Bayar");
    model.addColumn("Status");

    try {
        String sql = "SELECT * FROM pembayaran WHERE "
                   + "id_pembayaran LIKE ? OR "
                   + "id_reservasi LIKE ? OR "
                   + "status LIKE ?";

        PreparedStatement ps = koneksi.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        ps.setString(3, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_pembayaran"),
                rs.getString("id_reservasi"),
                rs.getInt("total_bayar"),
                rs.getString("tanggal_bayar"),
                rs.getString("status")
            });
        }

        tblPembayaran.setModel(model);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error pencarian: " + e.getMessage());
    }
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
        JOptionPane.showMessageDialog(null, 
            "Gagal mencetak laporan pembayaran: " + e.getMessage());
        e.printStackTrace();
    }
}

    public void cetakpembayaran(String srclaporanpembayaranjrxml, String select_id_pembayaran_id_reservasi_total_b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Class untuk mengelola akses database (CRUD)
 */
public class TransaksiRepository {

    // Insert data transaksi ke database
    public void insert(Transaksi t) throws SQLException {
        String sql = """
            INSERT INTO transaksi_snackbox
            (nama_pelanggan, no_hp, nama_paket, jumlah_box, harga_satuan,
             total, tanggal_ambil, status)
            VALUES (?,?,?,?,?,?,?,?)
        """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, t.getNamaPelanggan());
            ps.setString(2, t.getNoHp());
            ps.setString(3, t.getNamaPaket());
            ps.setInt(4, t.getJumlahBox());
            ps.setInt(5, t.getHargaSatuan());
            ps.setInt(6, t.getTotal());
            ps.setTimestamp(7, Timestamp.valueOf(t.getTanggalAmbil()));
            ps.setString(8, t.getStatus());
            ps.executeUpdate();
        }
    }

    // Mengambil semua data transaksi
    public List<Transaksi> selectAll() throws SQLException {
        List<Transaksi> list = new ArrayList<>();
        String sql = "SELECT * FROM transaksi_snackbox";

        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Transaksi t = new Transaksi();
                t.setId(rs.getInt("id"));
                t.namaPelanggan = rs.getString("nama_pelanggan");
                t.noHp = rs.getString("no_hp");
                t.namaPaket = rs.getString("nama_paket");
                t.jumlahBox = rs.getInt("jumlah_box");
                t.hargaSatuan = rs.getInt("harga_satuan");
                t.total = rs.getInt("total");
                t.tanggalAmbil =
                        rs.getTimestamp("tanggal_ambil").toLocalDateTime();
                t.status = rs.getString("status");
                list.add(t);
            }
        }
        return list;
    }

    // Update status transaksi
    public void updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE transaksi_snackbox SET status=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    // Hapus transaksi berdasarkan ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM transaksi_snackbox WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            int affected = ps.executeUpdate();

            // Validasi jika ID tidak ditemukan
            if (affected == 0) {
                throw new SQLException("ID tidak ditemukan");
            }
        }
    }
}
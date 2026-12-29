package dao;

import config.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Mahasiswa;
import model.Prodi;

public class MahasiswaDAO {

    public List<Prodi> getAllProdi() throws SQLException {
        List<Prodi> list = new ArrayList<>();
        String sql = "SELECT kode_prodi, nama_prodi FROM tb_prodi ORDER BY kode_prodi ASC";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Prodi(rs.getString("kode_prodi"), rs.getString("nama_prodi")));
            }
        }
        return list;
    }

    // Pencarian tanpa filter prodi (tetap dipertahankan sesuai modul).
    public List<Mahasiswa> searchJoin(String keyword) throws SQLException {
        return searchJoin(keyword, null);
    }

    // Pencarian LIKE + filter prodi. kodeProdi null/kosong = semua prodi.
    public List<Mahasiswa> searchJoin(String keyword, String kodeProdi) throws SQLException {
        List<Mahasiswa> list = new ArrayList<>();
        boolean pakaiFilter = kodeProdi != null && !kodeProdi.isEmpty();

        String sql = "SELECT m.nim, m.nama, m.kode_prodi, p.nama_prodi, m.angkatan "
                + "FROM tb_mahasiswa m INNER JOIN tb_prodi p ON m.kode_prodi = p.kode_prodi "
                + "WHERE (m.nim LIKE ? OR m.nama LIKE ? OR p.nama_prodi LIKE ?) "
                + (pakaiFilter ? "AND m.kode_prodi = ? " : "")
                + "ORDER BY m.nim ASC";
        String pola = "%" + keyword.trim() + "%";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);
            if (pakaiFilter) {
                ps.setString(4, kodeProdi);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Mahasiswa(
                            rs.getString("nim"), rs.getString("nama"),
                            rs.getString("kode_prodi"), rs.getString("nama_prodi"),
                            rs.getInt("angkatan")
                    ));
                }
            }
        }
        return list;
    }

    public void insert(Mahasiswa m) throws SQLException {
        String sql = "INSERT INTO tb_mahasiswa (nim, nama, kode_prodi, angkatan) VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getNim());
            ps.setString(2, m.getNama());
            ps.setString(3, m.getKodeProdi());
            ps.setInt(4, m.getAngkatan());
            ps.executeUpdate();
        }
    }

    // WAJIB memakai WHERE nim = ? agar hanya satu baris yang berubah.
    public void update(Mahasiswa m) throws SQLException {
        String sql = "UPDATE tb_mahasiswa SET nama = ?, kode_prodi = ?, angkatan = ? WHERE nim = ?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getNama());
            ps.setString(2, m.getKodeProdi());
            ps.setInt(3, m.getAngkatan());
            ps.setString(4, m.getNim());
            ps.executeUpdate();
        }
    }

    // WAJIB memakai WHERE nim = ? agar hanya satu baris yang terhapus.
    public void delete(String nim) throws SQLException {
        String sql = "DELETE FROM tb_mahasiswa WHERE nim = ?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nim);
            ps.executeUpdate();
        }
    }
}

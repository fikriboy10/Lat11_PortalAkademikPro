package dao;

import config.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.UserSession;

public class AuthDAO {

    public UserSession login(String username, String password) throws SQLException {
        String sql = "SELECT username, nama_lengkap, role FROM tb_users WHERE username = ? AND password = ?";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new UserSession(
                            rs.getString("username"),
                            rs.getString("nama_lengkap"),
                            rs.getString("role")
                    );
                }
            }
        }
        return null;
    }

    // Menyimpan akun baru ke tb_users. Username adalah PRIMARY KEY, sehingga
    // username ganda memunculkan SQLException (errorCode 1062).
    public void register(String username, String password, String namaLengkap, String role) throws SQLException {
        String sql = "INSERT INTO tb_users (username, password, nama_lengkap, role) VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, namaLengkap);
            ps.setString(4, role);
            ps.executeUpdate();
        }
    }
}

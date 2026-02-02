package repository;

import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;

import config.DatabaseConfig;
import model.User;

public class UserRepository {

    public void save(User user) throws Exception {
        System.out.println(">>> MASUK REPOSITORY");

        if (findByEmail(user.getEmail()) != null) {
            throw new Exception("Email sudah terdaftar!");
        }


        String sql = "INSERT INTO users (nama, email, password) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getNama());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            ps.executeUpdate();
            System.out.println(">>> INSERT SELESAI");
        }
    }

    public User findByEmail(String email) throws Exception {
        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setNama(rs.getString("nama"));
                    user.setEmail(rs.getString("email"));
                    user.setPassword(rs.getString("password"));
                    user.setCreatedAt(rs.getTimestamp("created_at")); // pastikan bisa null
                    return user;
                }
            }
        }

        return null;
    }


}


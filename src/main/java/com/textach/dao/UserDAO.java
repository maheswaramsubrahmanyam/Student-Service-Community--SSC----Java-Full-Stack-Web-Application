package com.textach.dao;
import com.textach.model.Users;
import java.sql.*;

public class UserDAO {
	 public static boolean create(Users u) throws SQLException {
	        String sql = "INSERT INTO users1 (username, email, password_hash, role) VALUES (?, ?, ?, ?)";
	        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	            ps.setString(1, u.getUsername());
	            ps.setString(2, u.getEmail());
	            ps.setString(3, u.getPasswordHash());
	            ps.setString(4, u.getRole());
	            int affected = ps.executeUpdate();
	            if (affected == 0) return false;
	            try (ResultSet rs = ps.getGeneratedKeys()) {
	                if (rs.next()) u.setId(rs.getInt(1));
	            }
	            return true;
	        }
	    }

	    public static Users findByUsernameOrEmail(String usernameOrEmail) throws SQLException {
	        String sql = "SELECT * FROM users1 WHERE username = ? OR email = ?";
	        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
	            ps.setString(1, usernameOrEmail);
	            ps.setString(2, usernameOrEmail);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    Users u = new Users();
	                    u.setId(rs.getInt("id"));
	                    u.setUsername(rs.getString("username"));
	                    u.setEmail(rs.getString("email"));
	                    u.setPasswordHash(rs.getString("password_hash"));
	                    u.setRole(rs.getString("role"));
	                    return u;
	                }
	            }
	        }
	        return null;
	    }

	    public static Users findById(int id) throws SQLException {
	        String sql = "SELECT * FROM users1 WHERE id = ?";
	        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
	            ps.setInt(1, id);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    Users u = new Users();
	                    u.setId(rs.getInt("id"));
	                    u.setUsername(rs.getString("username"));
	                    u.setEmail(rs.getString("email"));
	                    u.setPasswordHash(rs.getString("password_hash"));
	                    u.setRole(rs.getString("role"));
	                    return u;
	                }
	            }
	        }
	        return null;
	    }

}

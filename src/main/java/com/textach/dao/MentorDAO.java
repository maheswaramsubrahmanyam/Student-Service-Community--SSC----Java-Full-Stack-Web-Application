package com.textach.dao;

import com.textach.model.Mentor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MentorDAO {
    public static List<Mentor> listApproved() throws SQLException {
        String sql = "SELECT * FROM mentors1 WHERE status = 'approved' ORDER BY created_at DESC";
        List<Mentor> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Mentor m = new Mentor();
                m.setId(rs.getInt("id"));
                m.setUserId((Integer) rs.getObject("user_id"));
                m.setFullName(rs.getString("full_name"));
                m.setEmail(rs.getString("email"));
                m.setProfileImage(rs.getString("profile_image"));
                m.setBio(rs.getString("bio"));
                m.setStatus(rs.getString("status"));
                m.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(m);
            }
        }
        return list;
    }

    public static List<Mentor> listPending() throws SQLException {
        String sql = "SELECT * FROM mentors1 WHERE status = 'pending' ORDER BY created_at DESC";
        List<Mentor> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Mentor m = new Mentor();
                m.setId(rs.getInt("id"));
                m.setUserId((Integer) rs.getObject("user_id"));
                m.setFullName(rs.getString("full_name"));
                m.setEmail(rs.getString("email"));
                m.setProfileImage(rs.getString("profile_image"));
                m.setBio(rs.getString("bio"));
                m.setStatus(rs.getString("status"));
                m.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(m);
            }
        }
        return list;
    }

    public static Mentor findById(int id) throws SQLException {
        String sql = "SELECT * FROM mentors1 WHERE id = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Mentor m = new Mentor();
                    m.setId(rs.getInt("id"));
                    m.setUserId((Integer) rs.getObject("user_id"));
                    m.setFullName(rs.getString("full_name"));
                    m.setEmail(rs.getString("email"));
                    m.setProfileImage(rs.getString("profile_image"));
                    m.setBio(rs.getString("bio"));
                    m.setStatus(rs.getString("status"));
                    m.setCreatedAt(rs.getTimestamp("created_at"));
                    return m;
                }
            }
        }
        return null;
    }

    public static boolean create(Mentor m) throws SQLException {
        String sql = "INSERT INTO mentors1 (user_id, full_name, email, profile_image, bio, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            if (m.getUserId() == null) ps.setNull(1, Types.INTEGER); else ps.setInt(1, m.getUserId());
            ps.setString(2, m.getFullName());
            ps.setString(3, m.getEmail());
            ps.setString(4, m.getProfileImage());
            ps.setString(5, m.getBio());
            ps.setString(6, m.getStatus() == null ? "pending" : m.getStatus());
            int r = ps.executeUpdate();
            if (r > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) m.setId(rs.getInt(1));
                }
                return true;
            }
        }
        return false;
    }

    public static boolean updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE mentors1 SET status=? WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    public static boolean update(Mentor m) throws SQLException {
        String sql = "UPDATE mentors1 SET full_name=?, email=?, profile_image=?, bio=?, status=? WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, m.getFullName());
            ps.setString(2, m.getEmail());
            ps.setString(3, m.getProfileImage());
            ps.setString(4, m.getBio());
            ps.setString(5, m.getStatus());
            ps.setInt(6, m.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public static boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM mentors1 WHERE id = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

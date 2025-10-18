package com.textach.dao;
import com.textach.model.Content;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContentDAO {
	public static List<Content> listAll() throws SQLException {
        String sql = "SELECT * FROM content1 ORDER BY created_at DESC";
        List<Content> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Content ct = new Content();
                ct.setId(rs.getInt("id"));
                ct.setTitle(rs.getString("title"));
                ct.setDescription(rs.getString("description"));
                ct.setImageUrl(rs.getString("image_url"));
                ct.setCreatedBy((Integer)rs.getObject("created_by"));
                ct.setCreatedAt(rs.getTimestamp("created_at"));
                ct.setUpdatedAt(rs.getTimestamp("updated_at"));
                list.add(ct);
            }
        }
        return list;
    }

    public static Content findById(int id) throws SQLException {
        String sql = "SELECT * FROM content1 WHERE id = ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Content ct = new Content();
                    ct.setId(rs.getInt("id"));
                    ct.setTitle(rs.getString("title"));
                    ct.setDescription(rs.getString("description"));
                    ct.setImageUrl(rs.getString("image_url"));
                    ct.setCreatedBy((Integer)rs.getObject("created_by"));
                    ct.setCreatedAt(rs.getTimestamp("created_at"));
                    ct.setUpdatedAt(rs.getTimestamp("updated_at"));
                    return ct;
                }
            }
        }
        return null;
    }

    public static boolean create(Content ct) throws SQLException {
        String sql = "INSERT INTO content1 (title, description, image_url, created_by) VALUES (?, ?, ?, ?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, ct.getTitle());
            ps.setString(2, ct.getDescription());
            ps.setString(3, ct.getImageUrl());
            if (ct.getCreatedBy() == null) ps.setNull(4, Types.INTEGER); else ps.setInt(4, ct.getCreatedBy());
            int a = ps.executeUpdate();
            if (a == 0) return false;
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) ct.setId(rs.getInt(1));
            }
            return true;
        }
    }

    public static boolean update(Content ct) throws SQLException {
        String sql = "UPDATE content1 SET title=?, description=?, image_url=?, updated_at=NOW() WHERE id=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, ct.getTitle());
            ps.setString(2, ct.getDescription());
            ps.setString(3, ct.getImageUrl());
            ps.setInt(4, ct.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public static boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM content1 WHERE id = ?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }


}

package com.textach.dao;
import com.textach.model.Course;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public static List<Course> listAll() throws SQLException {
        String sql = "SELECT * FROM courses1 ORDER BY created_at DESC";
        List<Course> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Course co = new Course();
                co.setId(rs.getInt("id"));
                co.setCourseName(rs.getString("course_name"));
                co.setDescription(rs.getString("description"));
                co.setThumbnailUrl(rs.getString("thumbnail_url"));
                co.setVideoUrl(rs.getString("video_url"));
                co.setAddedBy((Integer) rs.getObject("added_by"));
                co.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(co);
            }
        }
        return list;
    }

    public static Course findById(int id) throws SQLException {
        String sql = "SELECT * FROM courses1 WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Course co = new Course();
                    co.setId(rs.getInt("id"));
                    co.setCourseName(rs.getString("course_name"));
                    co.setDescription(rs.getString("description"));
                    co.setThumbnailUrl(rs.getString("thumbnail_url"));
                    co.setVideoUrl(rs.getString("video_url"));
                    co.setAddedBy((Integer) rs.getObject("added_by"));
                    co.setCreatedAt(rs.getTimestamp("created_at"));
                    return co;
                }
            }
        }
        return null;
    }

    public static boolean create(Course course) throws SQLException {
        String sql = "INSERT INTO courses1 (course_name, description, thumbnail_url, video_url, added_by) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getDescription());
            ps.setString(3, course.getThumbnailUrl());
            ps.setString(4, course.getVideoUrl());

            if (course.getAddedBy() == null) {
                ps.setNull(5, Types.INTEGER);
            } else {
                ps.setInt(5, course.getAddedBy());
            }

            int r = ps.executeUpdate();
            if (r > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) course.setId(rs.getInt(1));
                }
                return true;
            }
        }
        return false;
    }

    public static boolean update(Course course) throws SQLException {
        String sql = "UPDATE courses1 SET course_name=?, description=?, thumbnail_url=?, video_url=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getDescription());
            ps.setString(3, course.getThumbnailUrl());
            ps.setString(4, course.getVideoUrl());
            ps.setInt(5, course.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public static boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM courses1 WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
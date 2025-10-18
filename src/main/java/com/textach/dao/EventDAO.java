package com.textach.dao;
import com.textach.model.Event;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class EventDAO {
	public static List<Event> listAll() throws SQLException {
        String sql = "SELECT * FROM events1 ORDER BY event_date DESC, created_at DESC";
        List<Event> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Event e = new Event();
                e.setId(rs.getInt("id"));
                e.setEventName(rs.getString("event_name"));
                e.setDescription(rs.getString("description"));
                e.setEventDate(rs.getDate("event_date"));
                e.setPaymentLink(rs.getString("payment_link"));
                e.setCreatedBy((Integer) rs.getObject("created_by"));
                e.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(e);
            }
        }
        return list;
    }

    public static Event findById(int id) throws SQLException {
        String sql = "SELECT * FROM events1 WHERE id = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Event e = new Event();
                    e.setId(rs.getInt("id"));
                    e.setEventName(rs.getString("event_name"));
                    e.setDescription(rs.getString("description"));
                    e.setEventDate(rs.getDate("event_date"));
                    e.setPaymentLink(rs.getString("payment_link"));
                    e.setCreatedBy((Integer) rs.getObject("created_by"));
                    e.setCreatedAt(rs.getTimestamp("created_at"));
                    return e;
                }
            }
        }
        return null;
    }

    public static boolean create(Event e) throws SQLException {
        String sql = "INSERT INTO events1 (event_name, description, event_date, payment_link, created_by) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getEventName());
            ps.setString(2, e.getDescription());
            if (e.getEventDate() != null) ps.setDate(3, e.getEventDate()); else ps.setNull(3, Types.DATE);
            ps.setString(4, e.getPaymentLink());
            if (e.getCreatedBy() == null) ps.setNull(5, Types.INTEGER); else ps.setInt(5, e.getCreatedBy());
            int r = ps.executeUpdate();
            if (r > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) e.setId(rs.getInt(1));
                }
                return true;
            }
        }
        return false;
    }

    public static boolean update(Event e) throws SQLException {
        String sql = "UPDATE events1 SET event_name=?, description=?, event_date=?, payment_link=? WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getEventName());
            ps.setString(2, e.getDescription());
            if (e.getEventDate() != null) ps.setDate(3, e.getEventDate()); else ps.setNull(3, Types.DATE);
            ps.setString(4, e.getPaymentLink());
            ps.setInt(5, e.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public static boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM events1 WHERE id = ?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

}

//
//package com.textach.dao;
//
//import com.textach.model.Job;
//import com.textach.dao.DBUtil;  // adjust import as per your DB connection utility
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class JobDAO {
//
//    public static List<Job> listAll() throws SQLException {
//        List<Job> jobs = new ArrayList<>();
//        String sql = "SELECT * FROM jobs1 ORDER BY created_at DESC";
//
//        try (Connection conn = DBUtil.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(sql);
//             ResultSet rs = stmt.executeQuery()) {
//
//            while (rs.next()) {
//                Job job = new Job();
//                job.setId(rs.getInt("id"));
//                job.setJobTitle(rs.getString("job_title"));
//                job.setCompany(rs.getString("company"));
//                job.setLocation(rs.getString("location"));
//                job.setJobDescription(rs.getString("job_description"));
//                job.setRequiredSkills(rs.getString("required_skills"));
//                job.setApplyLink(rs.getString("apply_link"));
//                job.setPostedBy(rs.getInt("posted_by"));
//                job.setCreatedAt(rs.getTimestamp("created_at"));
//
//                jobs.add(job);
//            }
//        }
//        return jobs;
//    }
//
//    public static boolean create(Job job) throws SQLException {
//        String sql = "INSERT INTO jobs1 (job_title, company, location, job_description, required_skills, apply_link, posted_by, created_at) " +
//                     "VALUES (?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";
//
//        try (Connection conn = DBUtil.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(sql)) {
//
//            stmt.setString(1, job.getJobTitle());
//            stmt.setString(2, job.getCompany());
//            stmt.setString(3, job.getLocation());
//            stmt.setString(4, job.getJobDescription());
//            stmt.setString(5, job.getRequiredSkills());
//            stmt.setString(6, job.getApplyLink());
//            stmt.setInt(7, job.getPostedBy());
//
//            int affected = stmt.executeUpdate();
//            return affected == 1;
//        }
//    }
//
//    public static boolean delete(int id) throws SQLException {
//        String sql = "DELETE FROM jobs1 WHERE id = ?";
//
//        try (Connection conn = DBUtil.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(sql)) {
//
//            stmt.setInt(1, id);
//            int affected = stmt.executeUpdate();
//            return affected == 1;
//        }
//    }
//
//    public static Job getJobById(int id) throws SQLException {
//        String sql = "SELECT * FROM jobs1 WHERE id = ?";
//        try (Connection conn = DBUtil.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setInt(1, id);
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                Job job = new Job();
//                job.setId(rs.getInt("id"));
//                job.setJobTitle(rs.getString("job_title"));
//                job.setCompany(rs.getString("company"));
//                job.setLocation(rs.getString("location"));
//                job.setJobDescription(rs.getString("job_description"));
//                job.setRequiredSkills(rs.getString("required_skills"));
//                job.setApplyLink(rs.getString("apply_link"));
//                job.setPostedBy(rs.getInt("posted_by"));
//                job.setCreatedAt(rs.getTimestamp("created_at"));
//                return job;
//            }
//            return null;
//        }
//    }
//
//    // Add this method:
//    public static boolean updateJob(Job job) throws SQLException {
//        String sql = "UPDATE jobs1 SET job_title = ?, company = ?, location = ?, job_description = ?, required_skills = ?, apply_link = ? WHERE id = ?";
//        try (Connection conn = DBUtil.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setString(1, job.getJobTitle());
//            ps.setString(2, job.getCompany());
//            ps.setString(3, job.getLocation());
//            ps.setString(4, job.getJobDescription());
//            ps.setString(5, job.getRequiredSkills());
//            ps.setString(6, job.getApplyLink());
//            ps.setInt(7, job.getId());
//            int rowsUpdated = ps.executeUpdate();
//            return rowsUpdated > 0;
//        }
//    }
//}
//
package com.textach.dao;

import com.textach.model.Job;
import com.textach.dao.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    // List all jobs
    public static List<Job> listAll() throws SQLException {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs1 ORDER BY created_at DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setJobTitle(rs.getString("job_title"));
                job.setJobDescription(rs.getString("job_description"));
                job.setRequiredSkills(rs.getString("required_skills"));
                job.setApplyLink(rs.getString("apply_link"));
                job.setPostedBy(rs.getInt("posted_by"));
                job.setCreatedAt(rs.getTimestamp("created_at"));

                jobs.add(job);
            }
        }
        return jobs;
    }

    // Create a new job
    public static boolean create(Job job) throws SQLException {
        String sql = "INSERT INTO jobs1 (job_title, job_description, required_skills, apply_link, posted_by, created_at) " +
                     "VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, job.getJobTitle());
            stmt.setString(2, job.getJobDescription());
            stmt.setString(3, job.getRequiredSkills());
            stmt.setString(4, job.getApplyLink());
            stmt.setInt(5, job.getPostedBy());

            int affected = stmt.executeUpdate();
            return affected == 1;
        }
    }

    // Delete a job
    public static boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM jobs1 WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int affected = stmt.executeUpdate();
            return affected == 1;
        }
    }

    // Get job by ID
    public static Job getJobById(int id) throws SQLException {
        String sql = "SELECT * FROM jobs1 WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setJobTitle(rs.getString("job_title"));
                job.setJobDescription(rs.getString("job_description"));
                job.setRequiredSkills(rs.getString("required_skills"));
                job.setApplyLink(rs.getString("apply_link"));
                job.setPostedBy(rs.getInt("posted_by"));
                job.setCreatedAt(rs.getTimestamp("created_at"));
                return job;
            }
            return null;
        }
    }

    // Update job
    public static boolean updateJob(Job job) throws SQLException {
        String sql = "UPDATE jobs1 SET job_title = ?, job_description = ?, required_skills = ?, apply_link = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, job.getJobTitle());
            ps.setString(2, job.getJobDescription());
            ps.setString(3, job.getRequiredSkills());
            ps.setString(4, job.getApplyLink());
            ps.setInt(5, job.getId());
            int rowsUpdated = ps.executeUpdate();
            return rowsUpdated > 0;
        }
    }
}

//package com.textach.servlet;
//import com.textach.dao.JobDAO;
//import com.textach.model.Job;
//import com.textach.model.Users;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.sql.SQLException;
//
//@WebServlet("/createJob")
//public class JobCreateServlet extends HttpServlet {
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        HttpSession s = req.getSession(false);
//        Users user = s != null ? (Users) s.getAttribute("user") : null;
//        if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) {
//            resp.sendRedirect(req.getContextPath() + "/login.jsp");
//            return;
//        }
//
//        Job j = new Job();
//        j.setJobTitle(req.getParameter("job_title"));
//        j.setJobDescription(req.getParameter("job_description"));
//        j.setRequiredSkills(req.getParameter("required_skills"));
//        j.setApplyLink(req.getParameter("apply_link"));
//        j.setPostedBy(user.getId());
//
//        try {
//            JobDAO.create(j);
//            resp.sendRedirect(req.getContextPath() + "/jobs");
//        } catch (SQLException ex) { throw new ServletException(ex); }
//    }
//}


package com.textach.servlet;

import com.textach.dao.JobDAO;
import com.textach.model.Job;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/createJob")
public class JobCreateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        Users user = s != null ? (Users) s.getAttribute("user") : null;

        // Only admin/mentor can post jobs
        if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        Job j = new Job();
        j.setJobTitle(req.getParameter("job_title"));
        j.setJobDescription(req.getParameter("job_description"));
        j.setRequiredSkills(req.getParameter("required_skills"));
        j.setApplyLink(req.getParameter("apply_link"));
        j.setPostedBy(user.getId());

        try {
            JobDAO.create(j);
            resp.sendRedirect(req.getContextPath() + "/jobs"); // redirect to jobs list
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }
}

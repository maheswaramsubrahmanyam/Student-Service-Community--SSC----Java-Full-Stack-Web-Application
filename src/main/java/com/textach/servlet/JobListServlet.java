package com.textach.servlet;
import com.textach.dao.JobDAO;
import com.textach.model.Job;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/jobs")
public class JobListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<Job> jobs = JobDAO.listAll();
            req.setAttribute("jobs", jobs);
            req.getRequestDispatcher("/jobs.jsp").forward(req, resp);
        } catch (SQLException ex) { throw new ServletException(ex); }
    }
}
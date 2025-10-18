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
//@WebServlet("/editJob")
//public class JobEditServlet extends HttpServlet {
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        String idStr = req.getParameter("id");
//        if (idStr == null) { resp.sendRedirect("jobs"); return; }
//        try {
//            Job j = JobDAO.findById(Integer.parseInt(idStr));
//            req.setAttribute("job", j);
//            req.getRequestDispatcher("/editJob.jsp").forward(req, resp);
//        } catch (SQLException ex) { throw new ServletException(ex); }
//    }
//
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        HttpSession s = req.getSession(false);
//        Users user = s != null ? (Users) s.getAttribute("user") : null;
//        if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) {
//            resp.sendRedirect(req.getContextPath() + "/login.jsp");
//            return;
//        }
//
//        try {
//            int id = Integer.parseInt(req.getParameter("id"));
//            Job j = JobDAO.findById(id);
//            if (j != null) {
//                j.setJobTitle(req.getParameter("job_title"));
//                j.setJobDescription(req.getParameter("job_description"));
//                j.setRequiredSkills(req.getParameter("required_skills"));
//                j.setApplyLink(req.getParameter("apply_link"));
//                JobDAO.update(j);
//            }
//            resp.sendRedirect(req.getContextPath() + "/jobs");
//        } catch (SQLException ex) { throw new ServletException(ex); }
//    }
//}

//// 2nd time 
//package com.textach.servlet;
//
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
//@WebServlet("/JobEditServlet")
//public class JobEditServlet extends HttpServlet {
//
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        Users user = (Users) request.getSession().getAttribute("user");
//        if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) {
//            response.sendRedirect("login.jsp");
//            return;
//        }
//
//        String idStr = request.getParameter("id");
//        if (idStr == null) {
//            response.sendRedirect("jobs.jsp");
//            return;
//        }
//
//        int id = Integer.parseInt(idStr);
//        Job job = null;
//		try {
//			job = JobDAO.getJobById(id);
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//        if (job == null) {
//            response.sendRedirect("jobs.jsp");
//            return;
//        }
//
//        request.setAttribute("job", job);
//        request.getRequestDispatcher("editJob.jsp").forward(request, response);
//    }
//
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        Users user = (Users) request.getSession().getAttribute("user");
//        if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) {
//            response.sendRedirect("login.jsp");
//            return;
//        }
//
//        int id = Integer.parseInt(request.getParameter("id"));
//        String jobTitle = request.getParameter("jobTitle");
//        String company = request.getParameter("company");
//        String location = request.getParameter("location");
//        String jobDescription = request.getParameter("jobDescription");
//        String requiredSkills = request.getParameter("requiredSkills");
//        String applyLink = request.getParameter("applyLink");
//
//        Job job = new Job();
//        job.setId(id);
//        job.setJobTitle(jobTitle);
//        job.setCompany(company);
//        job.setLocation(location);
//        job.setJobDescription(jobDescription);
//        job.setRequiredSkills(requiredSkills);
//        job.setApplyLink(applyLink);
//
//        boolean success = false;
//		try {
//			success = JobDAO.updateJob(job);
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//        if (success) {
//            response.sendRedirect("jobs.jsp?updated=true");
//        } else {
//            request.setAttribute("job", job);
//            request.setAttribute("error", "Failed to update job. Please try again.");
//            request.getRequestDispatcher("editJob.jsp").forward(request, response);
//        }
//    }
//}

// 3rd time 

package com.textach.servlet;

import com.textach.dao.JobDAO;
import com.textach.model.Job;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/editJob")
public class JobEditServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private JobDAO jobDAO;

    @Override
    public void init() throws ServletException {
        jobDAO = new JobDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String idParam = request.getParameter("id");
            if (idParam == null || idParam.isEmpty()) {
                response.sendRedirect("jobs.jsp");
                return;
            }

            int id = Integer.parseInt(idParam);
            Job job = jobDAO.getJobById(id);

            if (job == null) {
                request.setAttribute("error", "Job not found.");
                request.getRequestDispatcher("jobs.jsp").forward(request, response);
                return;
            }

            request.setAttribute("job", job);
            request.getRequestDispatcher("editJob.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Unable to load job for editing.");
            request.getRequestDispatcher("jobs.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String jobTitle = request.getParameter("jobTitle");
            String company = request.getParameter("company");
            String location = request.getParameter("location");
            String jobDescription = request.getParameter("jobDescription");
            String requiredSkills = request.getParameter("requiredSkills");
            String applyLink = request.getParameter("applyLink");

            Job job = new Job();
            job.setId(id);
            job.setJobTitle(jobTitle);
            job.setCompany(company);
            job.setLocation(location);
            job.setJobDescription(jobDescription);
            job.setRequiredSkills(requiredSkills);
            job.setApplyLink(applyLink);

            boolean updated = jobDAO.updateJob(job);

            if (updated) {
                response.sendRedirect("jobs.jsp");
            } else {
                request.setAttribute("error", "Failed to update job. Try again.");
                request.setAttribute("job", job);
                request.getRequestDispatcher("editJob.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while updating job.");
            request.getRequestDispatcher("editJob.jsp").forward(request, response);
        }
    }
}

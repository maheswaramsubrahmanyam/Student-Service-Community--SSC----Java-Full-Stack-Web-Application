package com.textach.servlet;
import com.textach.dao.CourseDAO;
import com.textach.model.Course;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/editCourse")
public class CourseEditServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null) { resp.sendRedirect("courses"); return; }
        try {
            Course c = CourseDAO.findById(Integer.parseInt(idStr));
            req.setAttribute("course", c);
            req.getRequestDispatcher("/editCourse.jsp").forward(req, resp);
        } catch (SQLException ex) { throw new ServletException(ex); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        Users user = s != null ? (Users) s.getAttribute("user") : null;
        if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Course c = CourseDAO.findById(id);
            if (c != null) {
                c.setCourseName(req.getParameter("course_name"));
                c.setDescription(req.getParameter("description"));
                c.setThumbnailUrl(req.getParameter("thumbnail_url"));
                c.setVideoUrl(req.getParameter("video_url"));
                CourseDAO.update(c);
            }
            resp.sendRedirect(req.getContextPath() + "/courses");
        } catch (SQLException ex) { throw new ServletException(ex); }
    }
}

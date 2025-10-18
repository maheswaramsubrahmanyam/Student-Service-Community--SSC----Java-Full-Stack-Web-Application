package com.textach.servlet;
import com.textach.dao.CourseDAO;
import com.textach.model.Course;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/createCourse")
public class CourseCreateServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        Users user = s != null ? (Users) s.getAttribute("user") : null;
        if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        Course c = new Course();
        c.setCourseName(req.getParameter("course_name"));
        c.setDescription(req.getParameter("description"));
        c.setThumbnailUrl(req.getParameter("thumbnail_url"));
        c.setVideoUrl(req.getParameter("video_url"));
        c.setAddedBy(user.getId());

        try {
            CourseDAO.create(c);
            resp.sendRedirect(req.getContextPath() + "/courses");
        } catch (SQLException ex) { throw new ServletException(ex); }
    }
}

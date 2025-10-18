package com.textach.servlet;

import com.textach.dao.CourseDAO;
import com.textach.model.Course;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/courses")
public class CourseListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<Course> courses = CourseDAO.listAll();
            req.setAttribute("courses", courses);
            req.getRequestDispatcher("/courses.jsp").forward(req, resp);
        } catch (SQLException ex) { throw new ServletException(ex); }
    }
}
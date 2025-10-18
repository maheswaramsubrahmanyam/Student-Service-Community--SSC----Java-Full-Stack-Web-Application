package com.textach.servlet;
import com.textach.dao.CourseDAO;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/deleteCourse")
public class CourseDeleteServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        Users user = s != null ? (Users) s.getAttribute("user") : null;
        if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp"); return;
        }
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            CourseDAO.delete(id);
            resp.sendRedirect(req.getContextPath() + "/courses");
        } catch (SQLException ex) { throw new ServletException(ex); }
    }
}
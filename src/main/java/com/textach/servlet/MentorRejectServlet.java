package com.textach.servlet;

import com.textach.dao.MentorDAO;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/rejectMentor")
public class MentorRejectServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        Users user = s != null ? (Users) s.getAttribute("user") : null;
        if (user == null || !"admin".equals(user.getRole())) { 
            resp.sendRedirect("login.jsp"); 
            return; 
        }
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            MentorDAO.updateStatus(id, "rejected");
            resp.sendRedirect(req.getContextPath() + "/mentorApproval.jsp"); 
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }
}

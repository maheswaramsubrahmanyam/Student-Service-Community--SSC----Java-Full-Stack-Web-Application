package com.textach.servlet;
import com.textach.dao.MentorDAO;
import com.textach.model.Mentor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/requestMentor")
public class MentorRegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Mentor m = new Mentor();
        m.setFullName(req.getParameter("full_name"));
        m.setEmail(req.getParameter("email"));
        m.setProfileImage(req.getParameter("profile_image"));
        m.setBio(req.getParameter("bio"));
        m.setStatus("pending");
        try {
            MentorDAO.create(m);
            resp.sendRedirect(req.getContextPath() + "/mentors?requested=1");
        } catch (SQLException ex) { throw new ServletException(ex); }
    }
}
package com.textach.servlet;
import com.textach.dao.UserDAO;
import com.textach.dao.HashUtil;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        String userKey = request.getParameter("userKey");
        String password = request.getParameter("password");

        if (userKey == null || password == null) {
            response.sendRedirect("login.jsp?error=1");
            return;
        }

        try {
            Users u = UserDAO.findByUsernameOrEmail(userKey);
            if (u != null && u.getPasswordHash().equals(HashUtil.sha256(password))) {
                HttpSession session = request.getSession();
                session.setAttribute("user", u);
                // role-based redirect
                switch (u.getRole()) {
                    case "admin":
                        response.sendRedirect(request.getContextPath() + "/adminpanel");
                        break;
                    case "mentor":
                        response.sendRedirect(request.getContextPath() + "/");
                        break;
                    default:
                        response.sendRedirect(request.getContextPath() + "/");
                        break;
                }
            } else {
                request.setAttribute("error", "Invalid credentials");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

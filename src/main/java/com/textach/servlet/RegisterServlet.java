package com.textach.servlet;

import com.textach.dao.UserDAO;
import com.textach.dao.HashUtil;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username").trim();
        String email = request.getParameter("email").trim();
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || role == null) {
            request.setAttribute("error", "Fill all fields");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        try {
            if (UserDAO.findByUsernameOrEmail(username) != null || UserDAO.findByUsernameOrEmail(email) != null) {
                request.setAttribute("error", "Username or email already exists");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
                return;
            }
            Users u = new Users();
            u.setUsername(username);
            u.setEmail(email);
            u.setPasswordHash(HashUtil.sha256(password));
            u.setRole(role);

            boolean created = UserDAO.create(u);
            if (created) {
                response.sendRedirect(request.getContextPath() + "/login.jsp?registered=1");
            } else {
                request.setAttribute("error", "Unable to create account");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

}

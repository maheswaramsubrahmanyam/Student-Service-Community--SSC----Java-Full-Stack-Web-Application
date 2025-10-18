package com.textach.servlet;
import com.textach.dao.ContentDAO;
import com.textach.model.Content;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
@WebServlet("/editContent")

public class ContentEditServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        HttpSession s = request.getSession(false);
        if (s == null) { response.sendRedirect("login.jsp"); return; }
        Users u = (Users) s.getAttribute("user");
        if (u == null || !"admin".equals(u.getRole())) { response.sendRedirect("login.jsp"); return; }

        String idStr = request.getParameter("id");
        if (idStr == null) { response.sendRedirect("adminpanel"); return; }
        try {
            Content ct = ContentDAO.findById(Integer.parseInt(idStr));
            request.setAttribute("content", ct);
            request.getRequestDispatcher("/editContent.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        HttpSession s = request.getSession(false);
        if (s == null) { response.sendRedirect("login.jsp"); return; }
        Users u = (Users) s.getAttribute("user");
        if (u == null || !"admin".equals(u.getRole())) { response.sendRedirect("login.jsp"); return; }

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String title = request.getParameter("title");
            String desc = request.getParameter("description");
            String image = request.getParameter("image_url");

            Content ct = ContentDAO.findById(id);
            if (ct != null) {
                ct.setTitle(title);
                ct.setDescription(desc);
                ct.setImageUrl(image);
                ContentDAO.update(ct);
            }
            response.sendRedirect(request.getContextPath() + "/adminpanel");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

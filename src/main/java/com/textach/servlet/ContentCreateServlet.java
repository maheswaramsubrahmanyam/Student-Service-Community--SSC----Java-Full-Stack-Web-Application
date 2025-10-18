package com.textach.servlet;
import com.textach.dao.ContentDAO;
import com.textach.model.Content;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/createContent")
public class ContentCreateServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws ServletException, IOException {
        HttpSession s = request.getSession(false);
        if (s == null) { response.sendRedirect("login.jsp"); return; }
        Users u = (Users) s.getAttribute("user");
        if (u == null || !"admin".equals(u.getRole())) { response.sendRedirect("login.jsp"); return; }

        String title = request.getParameter("title");
        String desc = request.getParameter("description");
        String image = request.getParameter("image_url");

        Content ct = new Content();
        ct.setTitle(title);
        ct.setDescription(desc);
        ct.setImageUrl(image);
        ct.setCreatedBy(u.getId());

        try {
            ContentDAO.create(ct);
            response.sendRedirect(request.getContextPath() + "/adminpanel");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
	

}

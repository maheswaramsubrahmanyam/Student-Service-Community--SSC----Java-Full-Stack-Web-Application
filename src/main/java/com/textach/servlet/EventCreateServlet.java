package com.textach.servlet;
import com.textach.dao.EventDAO;
import com.textach.model.Event;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

@WebServlet("/createEvent")
public class EventCreateServlet  extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        Users user = s != null ? (Users) s.getAttribute("user") : null;
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        Event e = new Event();
        e.setEventName(req.getParameter("event_name"));
        e.setDescription(req.getParameter("description"));
        String dateStr = req.getParameter("event_date");
        if (dateStr != null && !dateStr.isEmpty()) e.setEventDate(Date.valueOf(dateStr));
        e.setPaymentLink(req.getParameter("payment_link"));
        e.setCreatedBy(user.getId());

        try {
            EventDAO.create(e);
            resp.sendRedirect(req.getContextPath() + "/events");
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }
}

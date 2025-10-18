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

@WebServlet("/editEvent")
public class EventEditServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null) { resp.sendRedirect("events"); return; }
        try {
            Event e = EventDAO.findById(Integer.parseInt(idStr));
            req.setAttribute("event", e);
            req.getRequestDispatcher("/editEvent.jsp").forward(req, resp);
        } catch (SQLException ex) { throw new ServletException(ex); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        Users user = s != null ? (Users) s.getAttribute("user") : null;
        if (user == null || !"admin".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Event e = EventDAO.findById(id);
            if (e != null) {
                e.setEventName(req.getParameter("event_name"));
                e.setDescription(req.getParameter("description"));
                String dateStr = req.getParameter("event_date");
                e.setEventDate(dateStr != null && !dateStr.isEmpty() ? Date.valueOf(dateStr) : null);
                e.setPaymentLink(req.getParameter("payment_link"));
                EventDAO.update(e);
            }
            resp.sendRedirect(req.getContextPath() + "/events");
        } catch (SQLException ex) { throw new ServletException(ex); }
    }
}

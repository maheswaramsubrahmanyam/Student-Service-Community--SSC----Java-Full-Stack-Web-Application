//package com.textach.servlet;
//import com.textach.dao.MentorDAO;
//import com.textach.model.Mentor;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.sql.SQLException;
//import java.util.List;
//
//@WebServlet("/mentors")
//public class MentorListServlet extends HttpServlet {
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        try {
//            List<Mentor> mentors = MentorDAO.listApproved();
//            req.setAttribute("mentors", mentors);
//            req.getRequestDispatcher("/mentors.jsp").forward(req, resp);
//        } catch (SQLException ex) { throw new ServletException(ex); }
//    }
//}
//
//package com.textach.servlet;
//
//import com.textach.dao.MentorDAO;
//import com.textach.model.Mentor;
//import com.textach.model.Users;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.sql.SQLException;
//import java.util.List;
//
//@WebServlet("/mentors")
//public class MentorListServlet extends HttpServlet {
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        // Get logged-in user from session
//        HttpSession session = req.getSession(false);
//        Users user = (session != null) ? (Users) session.getAttribute("user") : null;
//
//        try {
//            if (user != null && "admin".equals(user.getRole())) {
//                // Admin: load pending mentors for approval
//                List<Mentor> pendingMentors = MentorDAO.listPending();
//                req.setAttribute("pendingMentors", pendingMentors);
//
//                // Also load approved mentors to display below
//                List<Mentor> approvedMentors = MentorDAO.listApproved();
//                req.setAttribute("mentors", approvedMentors);
//
//            } else {
//                // Normal users: only show approved mentors
//                List<Mentor> mentors = MentorDAO.listApproved();
//                req.setAttribute("mentors", mentors);
//            }
//
//            // Forward to JSP
//            req.getRequestDispatcher("/mentors.jsp").forward(req, resp);
//
//        } catch (SQLException e) {
//            throw new ServletException("Error retrieving mentors from database", e);
//        }
//    }
//}

//
//package com.textach.servlet;
//
//import com.textach.dao.MentorDAO;
//import com.textach.model.Mentor;
//import com.textach.model.Users;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.sql.SQLException;
//import java.util.List;
//
//@WebServlet("/mentors")
//public class MentorListServlet extends HttpServlet {
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        try {
//            List<Mentor> approvedMentors = MentorDAO.listApproved();
//            req.setAttribute("mentors", approvedMentors);
//
//            // Only admin sees pending mentors
//            HttpSession session = req.getSession(false);
//            if (session != null) {
//                Users user = (Users) session.getAttribute("user");
//                if (user != null && "admin".equals(user.getRole())) {
//                    List<Mentor> pendingMentors = MentorDAO.listPending();
//                    req.setAttribute("pendingMentors", pendingMentors);
//                }
//            }
//
//            req.getRequestDispatcher("/mentors.jsp").forward(req, resp);
//        } catch (SQLException ex) {
//            throw new ServletException(ex);
//        }
//    }
//}

package com.textach.servlet;

import com.textach.dao.MentorDAO;
import com.textach.model.Mentor;
import com.textach.model.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/mentors")
public class MentorListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Users user = session != null ? (Users) session.getAttribute("user") : null;

        try {
            // ✅ Get all approved mentors for everyone
            List<Mentor> approvedMentors = MentorDAO.listApproved();
            req.setAttribute("mentors", approvedMentors);

            // ✅ If logged-in user is admin, get pending mentor requests
            if (user != null && "admin".equals(user.getRole())) {
                List<Mentor> pendingMentors = MentorDAO.listPending();
                req.setAttribute("pendingMentors", pendingMentors);
            }

            // Forward request to mentors.jsp
            req.getRequestDispatcher("/mentors.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}


package com.textach.servlet;

import com.textach.dao.*;
import com.textach.model.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<Job> jobs = JobDAO.listAll();
            List<Event> events = EventDAO.listAll();
            List<Course> courses = CourseDAO.listAll();
            List<Mentor> mentors = MentorDAO.listApproved();  // Only approved mentors

            request.setAttribute("jobs", jobs);
            request.setAttribute("events", events);
            request.setAttribute("courses", courses);
            request.setAttribute("mentors", mentors);

            request.getRequestDispatcher("index.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Error loading home page data", e);
        }
    }
}

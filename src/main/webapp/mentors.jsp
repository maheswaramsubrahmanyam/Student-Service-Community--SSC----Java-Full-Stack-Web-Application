<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.textach.model.Mentor" %>
<%@ page import="com.textach.model.Users" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mentors - Student Service Community</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/style.css">
    <style>
        body { background-color: #f8f9fa; }
        .mentor-card { transition: transform 0.2s ease-in-out; }
        .mentor-card:hover { transform: scale(1.03); }
        .card-img-top { height: 250px; object-fit: cover; }
    </style>
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container py-5">

    <%
        Users user = (Users) session.getAttribute("user");

        // Admin pending mentors
        List<Mentor> pendingMentors = (List<Mentor>) request.getAttribute("pendingMentors");
        if (user != null && "admin".equals(user.getRole()) && pendingMentors != null && !pendingMentors.isEmpty()) {
    %>
        <h2 class="mb-4">Pending Mentor Requests</h2>
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Bio</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <% for (Mentor m : pendingMentors) { %>
                <tr>
                    <td><%= m.getFullName() %></td>
                    <td><%= m.getEmail() %></td>
                    <td><%= m.getBio() %></td>
                    <td>
                        <form action="approveMentor" method="post" style="display:inline;">
                            <input type="hidden" name="id" value="<%= m.getId() %>"/>
                            <button class="btn btn-success btn-sm">Approve</button>
                        </form>
                        <form action="rejectMentor" method="post" style="display:inline;">
                            <input type="hidden" name="id" value="<%= m.getId() %>"/>
                            <button class="btn btn-danger btn-sm">Reject</button>
                        </form>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
        <hr/>
    <% } %>

    <!-- Approved mentors visible to everyone -->
    <h1 class="text-center mb-5">Our Mentors</h1>
    <div class="row g-4">
        <%
            List<Mentor> mentors = (List<Mentor>) request.getAttribute("mentors");
            if (mentors != null && !mentors.isEmpty()) {
                for (Mentor m : mentors) {
                    String imgSrc = (m.getProfileImage() != null && !m.getProfileImage().isEmpty())
                                    ? m.getProfileImage()
                                    : "assets/default-profile.jpg";
        %>
            <div class="col-md-4">
                <div class="card h-100 shadow-sm mentor-card">
                    <img src="<%= imgSrc %>" class="card-img-top" alt="profile">
                    <div class="card-body">
                        <h5 class="card-title"><%= m.getFullName() %></h5>
                        <p class="card-text">
                            <%= (m.getBio() != null)
                                    ? (m.getBio().length() > 150
                                        ? m.getBio().substring(0,150) + "..."
                                        : m.getBio())
                                    : "" %>
                        </p>
                    </div>
                </div>
            </div>
        <%
                }
            } else {
        %>
            <div class="col-12">
                <p class="text-center text-muted">No mentors available at the moment.</p>
            </div>
        <%
            }
        %>
    </div>

    <!-- Mentor request form for students/guests -->
    <% if (user == null || "student".equals(user.getRole())) { %>
    <div class="mb-5 mt-5">
        <h2 class="mb-3">Request to Become a Mentor</h2>
        <form action="${pageContext.request.contextPath}/requestMentor" method="post" class="p-4 shadow bg-white rounded">
            <div class="mb-3">
                <label class="form-label">Full Name</label>
                <input type="text" name="full_name" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Profile Image URL</label>
                <input type="text" name="profile_image" class="form-control">
            </div>
            <div class="mb-3">
                <label class="form-label">Bio</label>
                <textarea name="bio" class="form-control" rows="4"></textarea>
            </div>
            <button type="submit" class="btn btn-primary">Request as Mentor</button>
        </form>
    </div>
    <% } %>

</div>

<%@ include file="footer.jsp" %>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

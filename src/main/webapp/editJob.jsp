<%@ page import="com.textach.model.Job" %>
<%@ page session="true" %>
<%
    Job j = (Job) request.getAttribute("job");
    com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");

    if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) {
        response.sendRedirect("login.jsp");
        return;
    }

    if (j == null) {
        out.println("<p>Job not found.</p>");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Job</title>
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
    <style>
        body {
            background-color: #f8f9fa;
            font-family: Arial, sans-serif;
        }
        .container {
            max-width: 650px;
            margin: 50px auto;
            background: #fff;
            padding: 25px;
            border-radius: 8px;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
        }
        h2 {
            color: #333;
            text-align: center;
            margin-bottom: 25px;
        }
        .form-control {
            margin-bottom: 15px;
        }
        button {
            width: 100%;
        }
    </style>
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container">
    <h2>Edit Job Posting</h2>

    <% if (request.getAttribute("error") != null) { %>
      <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
    <% } %>

    <form action="JobEditServlet" method="post">
        <input type="hidden" name="id" value="<%= j.getId() %>">

        <label for="jobTitle">Job Title</label>
        <input type="text" name="jobTitle" id="jobTitle" class="form-control" value="<%= j.getJobTitle() %>" required>

        <label for="company">Company Name</label>
        <input type="text" name="company" id="company" class="form-control" value="<%= j.getCompany() != null ? j.getCompany() : "" %>" required>

        <label for="location">Location</label>
        <input type="text" name="location" id="location" class="form-control" value="<%= j.getLocation() != null ? j.getLocation() : "" %>" required>

        <label for="jobDescription">Job Description</label>
        <textarea name="jobDescription" id="jobDescription" rows="4" class="form-control" required><%= j.getJobDescription() %></textarea>

        <label for="requiredSkills">Required Skills</label>
        <input type="text" name="requiredSkills" id="requiredSkills" class="form-control" value="<%= j.getRequiredSkills() != null ? j.getRequiredSkills() : "" %>" required>

        <label for="applyLink">Application Link</label>
        <input type="url" name="applyLink" id="applyLink" class="form-control" value="<%= j.getApplyLink() != null ? j.getApplyLink() : "" %>" required>

        <button type="submit" class="btn btn-primary">Update Job</button>
    </form>

    <br>
    <a href="jobs.jsp" class="btn btn-secondary w-100">Cancel</a>
</div>
<%@ include file="footer.jsp" %>

<script src="assets/js/bootstrap.bundle.min.js"></script>
</body>
</html>

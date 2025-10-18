<%@ page import="com.textach.dao.JobDAO,com.textach.model.Job,com.textach.model.Users" %>
<%@ page import="java.util.List" %>
<%@ page session="true" %>
<%
 List<Job> jobs = JobDAO.listAll();
 com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Jobs - Textach</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%@ include file="header.jsp" %>


<div class="container my-4">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="section-title">Job Updates</h2>
    <% if (user != null && ("admin".equals(user.getRole()) || "mentor".equals(user.getRole()))) { %>
      <a href="createJob.jsp" class="btn btn-success">Post Job</a>
    <% } %>
  </div>

  <div class="row gy-4">
    <% for (Job j : jobs) { %>
      <div class="col-md-4">
        <div class="card h-100 shadow-sm">
          <div class="card-body d-flex flex-column">
            <h5 class="card-title"><%= j.getJobTitle() %></h5>
            <p class="card-text"><%= j.getJobDescription() != null ? (j.getJobDescription().length()>140 ? j.getJobDescription().substring(0,140) + "..." : j.getJobDescription()) : "" %></p>
            <p class="text-muted">Skills: <%= j.getRequiredSkills() %></p>
            <div class="mt-auto">
              <a href="<%= j.getApplyLink() != null ? j.getApplyLink() : "#" %>" target="_blank" class="btn btn-primary">Apply</a>
              <% if (user != null && ("admin".equals(user.getRole()) || "mentor".equals(user.getRole()))) { %>
                <a href="editJob?id=<%= j.getId() %>" class="btn btn-outline-secondary btn-sm ms-2">Edit</a>
                <form action="deleteJob" method="post" style="display:inline;">
                  <input type="hidden" name="id" value="<%= j.getId() %>"/>
                  <button class="btn btn-danger btn-sm ms-2" onclick="return confirm('Delete job?')">Delete</button>
                </form>
              <% } %>
            </div>
          </div>
        </div>
      </div>
    <% } %>
  </div>
</div>
<%@ include file="footer.jsp" %>

</body>
</html>

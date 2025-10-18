<%@ page import="com.textach.dao.CourseDAO,com.textach.model.Course,com.textach.model.Users" %>
<%@ page import="java.util.List" %>
<%@ page session="true" %>
<%
 List<Course> courses = CourseDAO.listAll();
 com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Courses - Textach</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container my-4">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="section-title">Learning Courses</h2>
    <% if (user != null && ("admin".equals(user.getRole()) || "mentor".equals(user.getRole()))) { %>
      <a href="createCourse.jsp" class="btn btn-success">Add Course</a>
    <% } %>
  </div>

  <div class="row gy-4">
    <% for (Course c : courses) { %>
      <div class="col-md-4">
        <div class="card h-100 shadow-sm">
          <img src="<%= c.getThumbnailUrl() != null && !c.getThumbnailUrl().isEmpty() ? c.getThumbnailUrl() : "assets/default-course.jpg" %>" class="card-img-top" alt="thumb">
          <div class="card-body d-flex flex-column">
            <h5 class="card-title"><%= c.getCourseName() %></h5>
            <p class="card-text"><%= c.getDescription() != null ? (c.getDescription().length()>140 ? c.getDescription().substring(0,140) + "..." : c.getDescription()) : "" %></p>
            <div class="mt-auto">
              <a href="<%= c.getVideoUrl() != null ? c.getVideoUrl() : "#" %>" target="_blank" class="btn btn-primary">Watch</a>
              <% if (user != null && ("admin".equals(user.getRole()) || "mentor".equals(user.getRole()))) { %>
                <a href="editCourse?id=<%= c.getId() %>" class="btn btn-outline-secondary btn-sm ms-2">Edit</a>
                <form action="deleteCourse" method="post" style="display:inline;">
                  <input type="hidden" name="id" value="<%= c.getId() %>"/>
                  <button class="btn btn-danger btn-sm ms-2" onclick="return confirm('Delete course?')">Delete</button>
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

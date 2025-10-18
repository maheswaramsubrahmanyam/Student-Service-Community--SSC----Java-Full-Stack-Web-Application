<%@ page import="com.textach.model.Course" %>
<%@ page session="true" %>
<%
 Course c = (Course) request.getAttribute("course");
 com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
 if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) { response.sendRedirect("login.jsp"); return; }
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Edit Course</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body class="p-4">
<%@ include file="header.jsp" %>

<div class="container">
  <h2>Edit Course</h2>
  <form action="editCourse" method="post">
    <input type="hidden" name="id" value="<%= c.getId() %>"/>
    <div class="mb-3">
      <label class="form-label">Course Name</label>
      <input type="text" name="course_name" class="form-control" value="<%= c.getCourseName() %>" required>
    </div>
    <div class="mb-3">
      <label class="form-label">Description</label>
      <textarea name="description" class="form-control" rows="4"><%= c.getDescription() %></textarea>
    </div>
    <div class="mb-3">
      <label class="form-label">Thumbnail URL</label>
      <input type="url" name="thumbnail_url" class="form-control" value="<%= c.getThumbnailUrl() %>">
    </div>
    <div class="mb-3">
      <label class="form-label">Video URL</label>
      <input type="url" name="video_url" class="form-control" value="<%= c.getVideoUrl() %>">
    </div>
    <button class="btn btn-primary">Save</button>
  </form>
</div>
<%@ include file="footer.jsp" %>

</body>
</html>

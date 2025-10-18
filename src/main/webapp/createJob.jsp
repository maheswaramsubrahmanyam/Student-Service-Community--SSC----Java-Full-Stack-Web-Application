<%@ page session="true" %>
<%
 com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
 if (user == null || (!"admin".equals(user.getRole()) && !"mentor".equals(user.getRole()))) { response.sendRedirect("login.jsp"); return; }
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Create Job</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body class="p-4">
<%@ include file="header.jsp" %>
<div class="container">
  <h2>Create Job</h2>
  <form action="createJob" method="post">
    <div class="mb-3">
      <label class="form-label">Job Title</label>
      <input type="text" name="job_title" class="form-control" required>
    </div>
    <div class="mb-3">
      <label class="form-label">Job Description</label>
      <textarea name="job_description" class="form-control" rows="4"></textarea>
    </div>
    <div class="mb-3">
      <label class="form-label">Required Skills (comma separated)</label>
      <input type="text" name="required_skills" class="form-control">
    </div>
    <div class="mb-3">
      <label class="form-label">Apply Link</label>
      <input type="url" name="apply_link" class="form-control">
    </div>
    <button class="btn btn-primary">Post Job</button>
  </form>
</div>
<%@ include file="footer.jsp" %>

</body>
</html>

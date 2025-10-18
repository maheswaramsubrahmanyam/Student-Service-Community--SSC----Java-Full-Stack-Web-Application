<%@ page session="true" %>
<%
  com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
  if (user == null || !"admin".equals(user.getRole())) { response.sendRedirect("login.jsp"); return; }
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Create Content</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
  <%@ include file="header.jsp" %>
  <div class="form-wrap">
    <h2>Create Content</h2>
    <form action="createContent" method="post">
      <label>Title <input type="text" name="title" required /></label>
      <label>Description <textarea name="description" rows="5"></textarea></label>
      <label>Image URL <input type="url" name="image_url" /></label>
      <button type="submit">Create</button>
    </form>
  </div>
  <%@ include file="footer.jsp" %>
</body>
</html>

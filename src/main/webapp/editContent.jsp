<%@ page session="true" %>
<%@ page import="com.textach.model.Content" %>
<%
  com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
  if (user == null || !"admin".equals(user.getRole())) { response.sendRedirect("login.jsp"); return; }
  Content c = (Content) request.getAttribute("content");
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Edit Content</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%@ include file="header.jsp" %>

  <div class="form-wrap">
    <h2>Edit Content</h2>
    <form method="post" action="editContent">
      <input type="hidden" name="id" value="<%= c.getId() %>"/>
      <label>Title <input type="text" name="title" value="<%= c.getTitle() %>" required /></label>
      <label>Description <textarea name="description" rows="5"><%= c.getDescription() %></textarea></label>
      <label>Image URL <input type="url" name="image_url" value="<%= c.getImageUrl() %>" /></label>
      <button type="submit">Save</button>
    </form>
  </div>
  <%@ include file="footer.jsp" %>
  
</body>
</html>

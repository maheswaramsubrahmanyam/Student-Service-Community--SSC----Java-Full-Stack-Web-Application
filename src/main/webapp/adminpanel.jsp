<%@ page import="java.util.List" %>
<%@ page import="com.textach.model.Content" %>
<%@ page session="true" %>
<%
  com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
  if (user == null || !"admin".equals(user.getRole())) {
    response.sendRedirect("login.jsp");
    return;
  }
  List<Content> contents = (List<Content>) request.getAttribute("contents");
  if (contents == null) contents = new java.util.ArrayList<>();  // avoid null pointer
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Admin Panel - Textach</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
  <%@ include file="header.jsp" %>
  <nav>
    <ul class="admin-nav">
      <li><a href="createContent.jsp">Manage Content</a></li>
      <li><a href="jobs.jsp">Manage Jobs</a></li>
      <li><a href="events.jsp">Manage Events</a></li>
      <li><a href="courses.jsp">Manage Courses</a></li>
      <li><a href="mentors.jsp">Manage Mentors</a></li>
    </ul>
  </nav>

  <main class="container">
    <section>
      <h2 class="section-title">Manage Content</h2>
      <a class="btn" href="createContent.jsp">+ Create New</a>
      <table class="content-table">
        <thead><tr><th>ID</th><th>Title</th><th>Created At</th><th>Actions</th></tr></thead>
        <tbody>
          <% for (Content ct : contents) { %>
            <tr>
              <td><%= ct.getId() %></td>
              <td><%= ct.getTitle() %></td>
              <td><%= ct.getCreatedAt() %></td>
              <td class="table-actions">
                <a class="btn btn-outline" href="editContent?id=<%= ct.getId() %>">Edit</a>
                <form action="deleteContent" method="post" style="display:inline;">
                  <input type="hidden" name="id" value="<%= ct.getId() %>" />
                  <button class="btn btn-danger" type="submit" onclick="return confirm('Delete this?')">Delete</button>
                </form>
              </td>
            </tr>
          <% } %>
        </tbody>
      </table>
    </section>
  </main>
  <%@ include file="footer.jsp" %>
</body>
</html>

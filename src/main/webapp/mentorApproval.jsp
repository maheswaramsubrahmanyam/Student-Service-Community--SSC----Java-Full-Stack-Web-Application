<%@ page import="com.textach.dao.MentorDAO,com.textach.model.Mentor,com.textach.model.Users" %>
<%@ page import="java.util.List" %>
<%@ page session="true" %>
<%
 com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
 if (user == null || !"admin".equals(user.getRole())) { response.sendRedirect("login.jsp"); return; }
 List<Mentor> pending = MentorDAO.listPending();
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Mentor Approvals</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body class="p-4">
<%@ include file="header.jsp" %>

<div class="container">
  <h2>Mentor Requests</h2>
  <table class="table table-striped">
    <thead><tr><th>Name</th><th>Email</th><th>Bio</th><th>Action</th></tr></thead>
    <tbody>
      <% for (Mentor m : pending) { %>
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
</div>
<%@ include file="footer.jsp" %>

</body>
</html>

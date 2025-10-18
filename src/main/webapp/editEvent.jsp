<%@ page import="com.textach.model.Event" %>
<%@ page session="true" %>
<%
 Event e = (Event) request.getAttribute("event");
 com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
 if (user == null || !"admin".equals(user.getRole())) { response.sendRedirect("login.jsp"); return; }
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Edit Event</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body class="p-4">
<%@ include file="header.jsp" %>

<div class="container">
  <h2>Edit Event</h2>
  <form action="editEvent" method="post">
    <input type="hidden" name="id" value="<%= e.getId() %>"/>
    <div class="mb-3">
      <label class="form-label">Event Name</label>
      <input type="text" name="event_name" class="form-control" value="<%= e.getEventName() %>" required>
    </div>
    <div class="mb-3">
      <label class="form-label">Description</label>
      <textarea name="description" class="form-control" rows="4"><%= e.getDescription() %></textarea>
    </div>
    <div class="mb-3">
      <label class="form-label">Event Date</label>
      <input type="date" name="event_date" class="form-control" value="<%= e.getEventDate() %>">
    </div>
    <div class="mb-3">
      <label class="form-label">Payment Link</label>
      <input type="url" name="payment_link" class="form-control" value="<%= e.getPaymentLink() %>">
    </div>
    <button class="btn btn-primary">Save</button>
  </form>
</div>
<%@ include file="footer.jsp" %>

</body>
</html>

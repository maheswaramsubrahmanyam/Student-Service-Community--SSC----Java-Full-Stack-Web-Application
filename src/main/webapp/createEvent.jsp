<%@ page session="true" %>
<%
 com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
 if (user == null || !"admin".equals(user.getRole())) { response.sendRedirect("login.jsp"); return; }
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Create Event</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body class="p-4">
<%@ include file="header.jsp" %>
<div class="container reveal">
  <h2 class="section-title">Create Event</h2>
  <form action="createEvent" method="post">
    <div class="mb-3">
      <label class="form-label">Event Name</label>
      <input type="text" name="event_name" class="form-control" required>
    </div>
    <div class="mb-3">
      <label class="form-label">Description</label>
      <textarea name="description" class="form-control" rows="4"></textarea>
    </div>
    <div class="mb-3">
      <label class="form-label">Event Date</label>
      <input type="date" name="event_date" class="form-control">
    </div>
    <div class="mb-3">
      <label class="form-label">Payment / Registration Link (RuPay URL)</label>
      <input type="url" name="payment_link" class="form-control">
    </div>
    <button class="btn btn-primary">Create</button>
  </form>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>

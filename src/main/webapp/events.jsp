<%@ page import="com.textach.dao.EventDAO,com.textach.model.Event,com.textach.model.Users" %>
<%@ page import="java.util.List" %>
<%@ page session="true" %>
<%
    List<Event> events = EventDAO.listAll();
    com.textach.model.Users user = (com.textach.model.Users) session.getAttribute("user");
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Events - Textach</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%@ include file="header.jsp" %>


<div class="container my-4">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="section-title">Events</h2>
    <% if (user != null && "admin".equals(user.getRole())) { %>
      <a href="createEvent.jsp" class="btn btn-success">Create Event</a>
    <% } %>
  </div>

  <div class="row gy-4">
    <% for (Event e : events) { %>
      <div class="col-md-4">
        <div class="card h-100 shadow-sm">
          <div class="card-body d-flex flex-column">
            <h5 class="card-title"><%= e.getEventName() %></h5>
            <p class="card-text"><%= e.getDescription() != null ? (e.getDescription().length() > 150 ? e.getDescription().substring(0,150) + "..." : e.getDescription()) : "" %></p>
            <p class="text-muted mb-2">Date: <%= e.getEventDate() %></p>
            <div class="mt-auto">
              <a href="<%= e.getPaymentLink() != null ? e.getPaymentLink() : "#" %>" target="_blank" class="btn btn-primary">Register / Pay</a>
              <% if (user != null && "admin".equals(user.getRole())) { %>
                <a href="editEvent?id=<%= e.getId() %>" class="btn btn-outline-secondary btn-sm ms-2">Edit</a>
                <form action="deleteEvent" method="post" style="display:inline;">
                  <input type="hidden" name="id" value="<%= e.getId() %>"/>
                  <button class="btn btn-danger btn-sm ms-2" onclick="return confirm('Delete event?')">Delete</button>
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

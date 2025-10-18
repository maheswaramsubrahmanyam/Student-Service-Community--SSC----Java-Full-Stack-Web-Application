<%@ page session="true" %>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Login - Textach</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="form-wrap">
  <h2>Login</h2>
  <form method="post" action="login">
    <label>Username or Email
      <input type="text" name="userKey" required />
    </label>
    <label>Password
      <input type="password" name="password" required />
    </label>
    <button type="submit">Login</button>
  </form>
  <p>Don't have an account? <a href="register.jsp">Register</a></p>
  <% if (request.getParameter("registered") != null) { %>
    <p class="success">Registration successful. Please login.</p>
  <% } %>
  <% if (request.getAttribute("error") != null) { %>
    <p class="error"><%= request.getAttribute("error") %></p>
  <% } %>
</div>
</body>
</html>

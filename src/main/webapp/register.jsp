<%@ page session="false" %>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Register - Textach</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="form-wrap">
  <h2>Register</h2>
  <form method="post" action="register">
    <label>Username
      <input type="text" name="username" required />
    </label>
    <label>Email
      <input type="email" name="email" required />
    </label>
    <label>Password
      <input type="password" name="password" required />
    </label>
    <label>Role
      <select name="role" required>
        <option value="student">Student</option>
        <option value="mentor">Mentor</option>
        <option value="admin">Admin</option>
      </select>
    </label>
    <button type="submit">Register</button>
  </form>
  <% if (request.getAttribute("error") != null) { %>
    <p class="error"><%= request.getAttribute("error") %></p>
  <% } %>
</div>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
  com.textach.model.Users navUser = (com.textach.model.Users) session.getAttribute("user");
  boolean isAdminOrMentor = navUser != null && ("admin".equals(navUser.getRole()) || "mentor".equals(navUser.getRole()));
%>
<style>
/* Navbar */
.app-navbar {
    background: rgba(255, 255, 255, 0.95);
    backdrop-filter: blur(10px);
    
        padding: 0.8rem 2rem; /* Reduced padding */
    
    position: fixed;
    top: 0;
    width: 100%;
    z-index: 1000;
    box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
    display: flex;
    justify-content: space-between;
    align-items: center;
}

/* Logo */
.brand {
    font-size: 1.8rem;
    font-weight: 700;
    background: linear-gradient(45deg, #667eea, #764ba2);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    background-clip: text;
    display: flex;
    align-items: center;
    gap: 0.5rem;
}

.brand .logo {
    height: 50px;
    width: auto;
    border-radius: 5px;
}

/* Nav Links */
.menu {
    list-style: none;
    display: flex;
    gap: 2rem;
    align-items: center;
}

.menu a {
    color: #333;
    text-decoration: none;
    font-weight: 500;
    transition: all 0.3s ease;
    padding: 0.5rem 1rem;
    border-radius: 25px;
}

.menu a:hover {
    background: linear-gradient(45deg, #667eea, #764ba2);
    color: white;
    transform: translateY(-2px);
}

/* Actions */
.nav-actions {
    display: flex;
    gap: 1rem;
    align-items: center;
}

.user-pill {
    font-size: 0.95rem;
}

/* Buttons */
.btn {
    padding: 0.8rem 1.5rem;
    border: none;
    border-radius: 25px;
    background: linear-gradient(45deg, #667eea, #764ba2);
    color: white;
    cursor: pointer;
    transition: all 0.3s ease;
    font-weight: 600;
    text-decoration: none;
    display: inline-flex;
    align-items: center;
    gap: 0.5rem;
}

.btn:hover {
    transform: translateY(-2px);
    box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
}

.btn-outline {
    background: linear-gradient(45deg, #667eea, #764ba2);
    color: white;
    border-radius:25px;
    padding:11px;
    font-weight:bold;
    
    
}

.btn-outline:hover {
    background: none;
    border: 2px solid #667eea;
    color: black;
    font-weight:bold;
    border-radius:25px;
    padding:11px;
}

/* Mobile Responsive */
@media (max-width: 768px) {
    .menu {
        display: none;
    }
}
body {
    padding-top: 80px; /* Adjust based on navbar height */
}
</style>

<header class="app-navbar" role="banner"  >
  <a class="brand" href="index.jsp" style="font-size:25px;">
    <img src="https://res.cloudinary.com/divvthkh8/image/upload/v1754664754/SSClogo_h6ao2r-removebg-preview_ydrf3h.png" alt="SSC Logo" class="logo">
    STUDENT SERVICE COMMUNITY
  </a>

  <nav class="menu" role="navigation" >
      <a href="index.jsp">Home</a>
      <a href="events.jsp">Events</a>
      <a href="courses.jsp">Courses</a>
      <a href="mentors.jsp">Mentors</a>
      <a href="jobs.jsp">Jobs</a>
      <a href="about.jsp">About</a>
  </nav>

  <div class="nav-actions">
      w<% if (navUser == null) { %>
        <a class="btn-outline" href="login.jsp">Login</a>
        <a class="btn" href="register.jsp">Sign up</a>
      <% } else { %>
        <span class="user-pill">Hello, <strong><%= navUser.getUsername() %></strong></span>
        <% if (isAdminOrMentor) { %>
          <a class="btn" style="background: #ff9800;" href="adminpanel">Admin</a>
        <% } %>
        <a class="btn-outline" href="logout">Logout</a>
      <% } %>
  </div>
  
</header>

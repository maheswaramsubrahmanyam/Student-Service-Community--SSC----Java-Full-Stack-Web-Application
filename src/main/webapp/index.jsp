<%@ page import="com.textach.model.*" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page session="true" %>
<%
    Users user = (Users) session.getAttribute("user");

    List<Content> contents = (List<Content>) request.getAttribute("contents");
    List<Job> jobs = (List<Job>) request.getAttribute("jobs");
    List<Event> events = (List<Event>) request.getAttribute("events");
    List<Course> courses = (List<Course>) request.getAttribute("courses");
    List<Mentor> mentors = (List<Mentor>) request.getAttribute("mentors");

    SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
%>

<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <title>Textach - Home</title>
  <link rel="stylesheet" href="css/style.css">
  <link rel="stylesheet" href="assets/css/bootstrap.min.css">
</head>
<body>
<%@ include file="header.jsp" %>

  <% if(user != null) { %>
    <div class="container mt-3">
      <div class="alert alert-info">
        Welcome back, <strong><%= user.getUsername() %></strong>! Your role is <strong><%= user.getRole() %></strong>.
      </div>
    </div>
  <% } %>

  

  <main class="container mt-4">

    <!-- Content Section -->
    <section class="reveal">
      <h2 class="section-title">Latest Content</h2>
      <% if (contents == null || contents.isEmpty()) { %>
        <p>No content yet. Admins can add sections from the admin panel.</p>
      <% } else { %>
        <div class="row">
          <% for (Content ct : contents) { %>
            <div class="col-md-4 mb-3">
              <div class="card h-100 shadow-sm">
                <% if (ct.getImageUrl() != null && !ct.getImageUrl().isEmpty()) { %>
                  <img class="card-img-top" src="<%= ct.getImageUrl() %>" alt="Image">
                <% } %>
                <div class="card-body">
                  <h5 class="card-title"><%= ct.getTitle() %></h5>
                  <p class="card-text"><%= ct.getDescription() %></p>
                </div>
              </div>
            </div>
          <% } %>
        </div>
      <% } %>
    </section>

    <!-- Jobs Section -->
    <section class="reveal">
      <h2 class="section-title">Job Openings</h2>
      <% if (jobs == null || jobs.isEmpty()) { %>
        <p>No job postings available currently.</p>
      <% } else { %>
        <div class="row">
          <% for (Job job : jobs) { %>
            <div class="col-md-4 mb-3">
              <div class="card h-100 shadow-sm">
                <div class="card-body d-flex flex-column">
                  <h5 class="card-title"><%= job.getJobTitle() %></h5>
                  <p class="meta"><strong><%= job.getCompany() %></strong> • <%= job.getLocation() %></p>
                  <p class="card-text"><%= job.getJobDescription() %></p>
                  <div class="mt-auto">
                    <a href="<%= job.getApplyLink() %>" target="_blank" class="btn">Apply</a>
                  </div>
                </div>
              </div>
            </div>
          <% } %>
        </div>
      <% } %>
    </section>

    <!-- Events Section -->
    <section class="reveal">
      <h2 class="section-title">Upcoming Events</h2>
      <% if (user != null && ("admin".equals(user.getRole()) || "mentor".equals(user.getRole()))) { %>
        <a href="addevent.jsp" class="btn btn-primary mb-3">Add New Event</a>
      <% } %>
      <% if (events == null || events.isEmpty()) { %>
        <p>No upcoming events.</p>
      <% } else { %>
        <div class="row">
          <% for (Event event : events) { %>
            <div class="col-md-4 mb-3">
              <div class="card h-100 shadow-sm">
                <div class="card-body d-flex flex-column">
                  <h5 class="card-title"><%= event.getTitle() %></h5>
                  <p class="meta">
                    <% if(event.getDate() != null) { %>
                      <span class="chip">📅 <%= sdf.format(event.getDate()) %></span>
                    <% } %>
                    <% if(event.getLocation() != null) { %>
                      <span class="chip" style="margin-left:6px;">📍 <%= event.getLocation() %></span>
                    <% } %>
                  </p>
                  <p class="card-text"><%= event.getDescription() %></p>
                </div>
              </div>
            </div>
          <% } %>
        </div>
      <% } %>
    </section>

    <!-- Courses Section -->
    <section class="reveal">
      <h2 class="section-title">Available Courses</h2>
      <% if (courses == null || courses.isEmpty()) { %>
        <p>No courses available.</p>
      <% } else { %>
        <div class="row">
          <% for (Course course : courses) { %>
            <div class="col-md-4 mb-3">
              <div class="card h-100 shadow-sm">
                <% if (course.getThumbnailUrl() != null && !course.getThumbnailUrl().isEmpty()) { %>
                  <img class="card-img-top" src="<%= course.getThumbnailUrl() %>" alt="Course">
                <% } %>
                <div class="card-body d-flex flex-column">
                  <h5 class="card-title"><%= course.getTitle() %></h5>
                  <% if(course.getInstructor() != null) { %>
                    <p class="meta">by <%= course.getInstructor() %></p>
                  <% } %>
                  <p class="card-text"><%= course.getDescription() %></p>
                </div>
              </div>
            </div>
          <% } %>
        </div>
      <% } %>
    </section>

    <!-- Mentors Section -->
    <section>
      <h2 class="section-title">Mentors</h2>
      <% if (mentors == null || mentors.isEmpty()) { %>
        <p>No mentors registered.</p>
      <% } else { %>
        <div class="row">
          <% for (Mentor mentor : mentors) { %>
            <div class="col-md-4 mb-3">
              <div class="card h-100 shadow-sm">
                <% String profile = (mentor.getProfileImage()!=null && !mentor.getProfileImage().isEmpty()) ? mentor.getProfileImage() : "assets/default-profile.jpg"; %>
                <img class="card-img-top" src="<%= profile %>" alt="Mentor">
                <div class="card-body">
                  <h5 class="card-title"><%= mentor.getName() %></h5>
                  <p class="meta"><%= mentor.getExpertise() %></p>
                  <p class="card-text">Contact: <a href="mailto:<%= mentor.getEmail() %>"><%= mentor.getEmail() %></a></p>
                </div>
              </div>
            </div>
          <% } %>
        </div>
      <% } %>
    </section>

  </main>
<%@ include file="footer.jsp" %>

  <script src="js/main.js"></script>
  <script src="assets/js/bootstrap.bundle.min.js"></script>
</body>
</html>



<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

<style>
.footer {
  background-color: #ffffff;
  border-top: 1px solid #ddd;
  padding: 2rem;
  font-family: Arial, sans-serif;
  color: #333;
}

.footer-content {
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
  gap: 2rem;
}

.footer-section {
  flex: 1 1 250px;
}

.footer-section h3 {
  margin-bottom: 1rem;
  color: #5a2ea6;
}

.footer-section p {
  line-height: 1.5;
  color: #555;
}

.social-links a {
  color: #5a2ea6;
  margin-right: 1rem;
  font-size: 1.3rem;
  transition: color 0.2s;
}

.social-links a:hover {
  color: #ff9800;
}

.footer-bottom {
  text-align: center;
  margin-top: 1.5rem;
  font-size: 0.9rem;
  color: #666;
  border-top: 1px solid #ddd;
  padding-top: 1rem;
}

.footer-section ul {
  list-style: none;
  padding: 0;
}

.footer-section ul li {
  margin-bottom: 0.8rem;
}

.footer-section ul li a {
  color: #5a2ea6;
  text-decoration: none;
  opacity: 0.9;
  transition: color 0.2s;
}

.footer-section ul li a:hover {
  color: #ff9800;
}
</style>

<footer class="footer">
  <div class="footer-content">
    <!-- SSC Description -->
    <div class="footer-section">
      <h3><i class="fas fa-users"></i> SSC</h3>
      <p>
        Empowering students through technology, learning, and opportunities. 
        Join our community to access job opportunities, events, hackathons, 
        and learning resources.
      </p>
    </div>

    <!-- Social Links -->
    <div class="footer-section">
      <h3>Connect With Us</h3>
      <div class="social-links">
        <a href="https://www.instagram.com/YOUR_INSTAGRAM_USERNAME" target="_blank" title="Instagram"><i class="fab fa-instagram"></i></a>
        <a href="https://www.youtube.com/YOUR_CHANNEL" target="_blank" title="YouTube"><i class="fab fa-youtube"></i></a>
        <a href="https://www.linkedin.com/in/maheswaram-subrahmanyam-361238275/" target="_blank" title="LinkedIn"><i class="fab fa-linkedin"></i></a>
        <a href="https://github.com/maheswaramsubrahmanyam" target="_blank" title="GitHub"><i class="fab fa-github"></i></a>
        <a href="https://wa.me/7569399294" target="_blank" title="WhatsApp"><i class="fab fa-whatsapp"></i></a>
      </div>
    </div>

    <!-- Quick Links -->
    <div class="footer-section">
      <h3>Quick Links</h3>
      <ul>
        <li><a href="index.jsp">Home</a></li>
        <li><a href="events.jsp">Events</a></li>
        <li><a href="jobs.jsp">Jobs</a></li>
        <li><a href="courses.jsp">Learning</a></li>
      </ul>
    </div>
  </div>

  <!-- Footer Bottom -->
  <div class="footer-bottom">
    <p>&copy; <%= java.time.Year.now() %> Student Service Community. All rights reserved.</p>
    <p>Empowering Students Through Technology</p>
  </div>
</footer>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>About - SSC Student Service Community</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: #333;
            line-height: 1.6;
        }

        /* Navbar */
        .navbar {
            background: rgba(255, 255, 255, 0.95);
            backdrop-filter: blur(10px);
            padding: 1rem 2rem;
            position: fixed;
            top: 0;
            width: 100%;
            z-index: 1000;
            box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .logo {
            font-size: 1.8rem;
            font-weight: 700;
            background: linear-gradient(45deg, #667eea, #764ba2);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
            display: flex;
            align-items: center;
        }

        .logo img {
            height: 70px;
            width: auto;
            margin-right: 10px;
            border-radius: 5px;
        }

        .nav-links {
            list-style: none;
            display: flex;
            gap: 2rem;
            align-items: center;
        }

        .nav-links a {
            color: #333;
            text-decoration: none;
            font-weight: 500;
            transition: all 0.3s ease;
            padding: 0.5rem 1rem;
            border-radius: 25px;
        }

        .nav-links a:hover {
            background: linear-gradient(45deg, #667eea, #764ba2);
            color: white;
            transform: translateY(-2px);
        }

        .nav-controls {
            display: flex;
            gap: 1rem;
            align-items: center;
        }

        .auth-btn {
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

        .auth-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
        }

        /* Main Content */
        .main-content {
            padding-top: 100px;
            min-height: 100vh;
        }

        .page-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 4rem 2rem;
            text-align: center;
            position: relative;
            overflow: hidden;
        }

        .page-header::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            bottom: 0;
            background: url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><defs><pattern id="grain" width="100" height="100" patternUnits="userSpaceOnUse"><circle cx="50" cy="50" r="1" fill="white" opacity="0.1"/></pattern></defs><rect width="100" height="100" fill="url(%23grain)"/></svg>');
            opacity: 0.3;
        }

        .page-header h1 {
            font-size: 3rem;
            font-weight: 700;
            margin-bottom: 1rem;
            position: relative;
            z-index: 2;
        }

        .page-header p {
            font-size: 1.2rem;
            opacity: 0.9;
            max-width: 600px;
            margin: 0 auto;
            position: relative;
            z-index: 2;
        }

        .section {
            padding: 4rem 2rem;
            background: white;
        }

        .section:nth-child(even) {
            background: #f8f9ff;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
        }

        .section-header {
            text-align: center;
            margin-bottom: 3rem;
        }

        .section-header h2 {
            font-size: 2.5rem;
            font-weight: 700;
            color: #333;
            margin-bottom: 1rem;
        }

        .section-header p {
            color: #666;
            font-size: 1.1rem;
            max-width: 600px;
            margin: 0 auto;
        }

        .grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 2rem;
            margin-top: 3rem;
        }

        .card {
            background: white;
            padding: 2rem;
            border-radius: 20px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            transition: all 0.3s ease;
            text-align: center;
        }

        .card:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);
        }

        .card i {
            font-size: 3rem;
            color: #667eea;
            margin-bottom: 1rem;
        }

        .card h3 {
            font-size: 1.5rem;
            font-weight: 600;
            color: #333;
            margin-bottom: 1rem;
        }

        .card p {
            color: #666;
            line-height: 1.6;
        }

        .team-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 2rem;
            margin-top: 3rem;
        }

        .team-member {
            background: white;
            border-radius: 20px;
            overflow: hidden;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            transition: all 0.3s ease;
        }

        .team-member:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);
        }

        .team-member img {
            width: 100%;
            height: 200px;
            object-fit: cover;
        }

        .team-member-info {
            padding: 1.5rem;
            text-align: center;
        }

        .team-member-info h3 {
            font-size: 1.3rem;
            font-weight: 600;
            color: #333;
            margin-bottom: 0.5rem;
        }

        .team-member-info p {
            color: #667eea;
            font-weight: 500;
            margin-bottom: 0.5rem;
        }

        .team-member-info .bio {
            color: #666;
            font-size: 0.9rem;
            line-height: 1.5;
        }

        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 2rem;
            margin-top: 3rem;
        }

        .stat-card {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 2rem;
            border-radius: 20px;
            text-align: center;
            transition: all 0.3s ease;
        }

        .stat-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 35px rgba(102, 126, 234, 0.3);
        }

        .stat-number {
            font-size: 3rem;
            font-weight: 700;
            display: block;
            margin-bottom: 0.5rem;
        }

        .stat-label {
            font-size: 1.1rem;
            opacity: 0.9;
        }

        .contact-info {
            background: white;
            padding: 2rem;
            border-radius: 20px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            margin-top: 2rem;
        }

        .contact-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 2rem;
        }

        .contact-item {
            display: flex;
            align-items: center;
            gap: 1rem;
            padding: 1rem;
            background: #f8f9ff;
            border-radius: 10px;
        }

        .contact-item i {
            font-size: 1.5rem;
            color: #667eea;
        }

        .contact-item div h4 {
            font-size: 1.1rem;
            font-weight: 600;
            color: #333;
            margin-bottom: 0.25rem;
        }

        .contact-item div p {
            color: #666;
            font-size: 0.9rem;
        }

        /* Footer */
        .footer {
            background: linear-gradient(135deg, #2c3e50 0%, #34495e 100%);
            color: white;
            padding: 4rem 2rem 2rem;
        }

        .footer-content {
            max-width: 1200px;
            margin: 0 auto;
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 3rem;
            margin-bottom: 3rem;
        }

        .footer-section h3 {
            font-size: 1.3rem;
            margin-bottom: 1rem;
            color: #667eea;
        }

        .footer-section p {
            line-height: 1.6;
            opacity: 0.9;
        }

        .social-links {
            display: flex;
            gap: 1rem;
            margin-top: 1rem;
        }

        .social-links a {
            width: 45px;
            height: 45px;
            border-radius: 50%;
            background: linear-gradient(45deg, #667eea, #764ba2);
            display: flex;
            align-items: center;
            justify-content: center;
            color: white;
            text-decoration: none;
            transition: all 0.3s ease;
            font-size: 1.2rem;
        }

        .social-links a:hover {
            transform: translateY(-3px) scale(1.1);
            box-shadow: 0 8px 25px rgba(102, 126, 234, 0.4);
        }

        .footer-bottom {
            border-top: 1px solid rgba(255, 255, 255, 0.1);
            padding-top: 2rem;
            text-align: center;
        }

        .footer-bottom p {
            margin: 0.5rem 0;
            opacity: 0.8;
            font-size: 0.9rem;
        }

        /* Responsive Design */
        @media (max-width: 768px) {
            .page-header h1 {
                font-size: 2.5rem;
            }

            .section-header h2 {
                font-size: 2rem;
            }

            .grid {
                grid-template-columns: 1fr;
            }

            .team-grid {
                grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            }

            .stats-grid {
                grid-template-columns: repeat(2, 1fr);
            }

            .contact-grid {
                grid-template-columns: 1fr;
            }
        }

        @media (max-width: 480px) {
            .navbar {
                padding: 1rem;
            }

            .nav-links {
                display: none;
            }

            .page-header {
                padding: 3rem 1rem;
            }

            .page-header h1 {
                font-size: 2rem;
            }

            .section {
                padding: 3rem 1rem;
            }

            .stats-grid {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
    <!-- Navbar -->
    <%@ include file="header.jsp" %>
    

    <!-- Main Content -->
    <div class="main-content">
        <!-- Page Header -->
        <div class="page-header">
            <h1><i class="fas fa-info-circle"></i> About SSC</h1>
            <p>Empowering students through technology, learning, and opportunities. Discover our mission, vision, and the team behind Student Service Community.</p>
        </div>

        <!-- Mission & Vision Section -->
        <section class="section">
            <div class="container">
                <div class="section-header">
                    <h2>Our Mission & Vision</h2>
                    <p>Building a community that bridges the gap between education and industry</p>
                </div>
                <div class="grid">
                    <div class="card">
                        <i class="fas fa-bullseye"></i>
                        <h3>Our Mission</h3>
                        <p>To empower students with the skills, knowledge, and opportunities they need to succeed in the tech industry. We connect students with mentors, job opportunities, and learning resources to accelerate their career growth.</p>
                    </div>
                    <div class="card">
                        <i class="fas fa-eye"></i>
                        <h3>Our Vision</h3>
                        <p>To become the leading platform that transforms how students learn, connect, and grow in the technology sector. We envision a world where every student has access to quality education and career opportunities.</p>
                    </div>
                    <div class="card">
                        <i class="fas fa-heart"></i>
                        <h3>Our Values</h3>
                        <p>Innovation, Collaboration, Excellence, and Student Success. We believe in fostering a supportive community where students can learn, grow, and achieve their dreams together.</p>
                    </div>
                </div>
            </div>
        </section>

        <!-- Services Section -->
        <section class="section">
            <div class="container">
                <div class="section-header">
                    <h2>What We Offer</h2>
                    <p>Comprehensive services designed to accelerate your career in technology</p>
                </div>
                <div class="grid">
                    <div class="card">
                        <i class="fas fa-calendar-alt"></i>
                        <h3>Events & Workshops</h3>
                        <p>Access to tech events, hackathons, workshops, and networking opportunities. Connect with industry professionals and like-minded students.</p>
                    </div>
                    <div class="card">
                        <i class="fas fa-briefcase"></i>
                        <h3>Job Opportunities</h3>
                        <p>Direct access to job postings from top tech companies. Get personalized job recommendations based on your skills and interests.</p>
                    </div>
                    <div class="card">
                        <i class="fas fa-graduation-cap"></i>
                        <h3>Learning Resources</h3>
                        <p>Comprehensive learning paths for programming languages like Python, Java, C, and C++. Interactive tutorials and real-world projects.</p>
                    </div>
                    <div class="card">
                        <i class="fas fa-chalkboard-teacher"></i>
                        <h3>Mentorship</h3>
                        <p>Connect with experienced mentors from various tech companies. Get guidance on career development, technical skills, and industry insights.</p>
                    </div>
                    <div class="card">
                        <i class="fas fa-users"></i>
                        <h3>Community</h3>
                        <p>Join a vibrant community of students, professionals, and tech enthusiasts. Share knowledge, collaborate on projects, and build lasting connections.</p>
                    </div>
                    <div class="card">
                        <i class="fas fa-trophy"></i>
                        <h3>Recognition</h3>
                        <p>Earn badges and certificates for your achievements. Build a portfolio that showcases your skills and accomplishments to potential employers.</p>
                    </div>
                </div>
            </div>
        </section>

        <!-- Our Story Section -->
        <section class="section">
            <div class="container">
                <div class="section-header">
                    <h2>Our Story</h2>
                    <p>The journey of SSC from a small student initiative to a thriving community</p>
                </div>
                <div style="max-width: 800px; margin: 0 auto; text-align: center;">
                    <p style="font-size: 1.1rem; color: #666; line-height: 1.8; margin-bottom: 2rem;">
                        Student Service Community (SSC) was founded in 2020 by a group of passionate students who recognized the challenges faced by their peers in accessing quality education and career opportunities in the tech industry.
                    </p>
                    <p style="font-size: 1.1rem; color: #666; line-height: 1.8; margin-bottom: 2rem;">
                        What started as a small WhatsApp group for sharing job opportunities has grown into a comprehensive platform serving thousands of students across multiple colleges and universities. Our community has helped hundreds of students secure internships and full-time positions at top tech companies.
                    </p>
                    <p style="font-size: 1.1rem; color: #666; line-height: 1.8;">
                        Today, SSC continues to evolve and expand, offering innovative solutions to bridge the gap between academic learning and industry requirements. We remain committed to our founding principle: empowering students to achieve their dreams in technology.
                    </p>
                </div>
            </div>
        </section>

        <!-- Statistics Section -->
        <section class="section">
            <div class="container">
                <div class="section-header">
                    <h2>Our Impact</h2>
                    <p>Numbers that tell our success story</p>
                </div>
                <div class="stats-grid">
                    <div class="stat-card">
                        <span class="stat-number">10,000+</span>
                        <span class="stat-label">Students Served</span>
                    </div>
                    <div class="stat-card">
                        <span class="stat-number">500+</span>
                        <span class="stat-label">Events Hosted</span>
                    </div>
                    <div class="stat-card">
                        <span class="stat-number">200+</span>
                        <span class="stat-label">Mentors</span>
                    </div>
                    <div class="stat-card">
                        <span class="stat-number">1,500+</span>
                        <span class="stat-label">Jobs Secured</span>
                    </div>
                    <div class="stat-card">
                        <span class="stat-number">50+</span>
                        <span class="stat-label">Partner Companies</span>
                    </div>
                    <div class="stat-card">
                        <span class="stat-number">25+</span>
                        <span class="stat-label">Colleges</span>
                    </div>
                </div>
            </div>
        </section>

        <!-- Team Section -->
        <section class="section">
            <div class="container">
                <div class="section-header">
                    <h2>Meet Our Team</h2>
                    <p>The passionate individuals behind SSC's success</p>
                </div>
                <div class="team-grid">
                    <div class="team-member">
                        <img src="https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400&h=250&fit=crop" alt="Founder">
                        <div class="team-member-info">
                            <h3>Alex Johnson</h3>
                            <p>Founder & CEO</p>
                            <div class="bio">Computer Science graduate with 5+ years in tech industry. Passionate about student empowerment and community building.</div>
                        </div>
                    </div>
                    <div class="team-member">
                        <img src="https://images.unsplash.com/photo-1494790108755-2616b612b786?w=400&h=250&fit=crop" alt="CTO">
                        <div class="team-member-info">
                            <h3>Sarah Chen</h3>
                            <p>CTO & Lead Developer</p>
                            <div class="bio">Full-stack developer with expertise in modern web technologies. Leads our technical initiatives and platform development.</div>
                        </div>
                    </div>
                    <div class="team-member">
                        <img src="https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=400&h=250&fit=crop" alt="Head of Operations">
                        <div class="team-member-info">
                            <h3>Mike Rodriguez</h3>
                            <p>Head of Operations</p>
                            <div class="bio">Operations expert with experience in scaling startups. Manages day-to-day operations and strategic partnerships.</div>
                        </div>
                    </div>
                    <div class="team-member">
                        <img src="https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=400&h=250&fit=crop" alt="Community Manager">
                        <div class="team-member-info">
                            <h3>Emily Davis</h3>
                            <p>Community Manager</p>
                            <div class="bio">Community building specialist who ensures our students have the best experience and support throughout their journey.</div>
                        </div>
                    </div>
                </div>
            </div>
        </section>

        <!-- Contact Section -->
        <section class="section">
            <div class="container">
                <div class="section-header">
                    <h2>Get In Touch</h2>
                    <p>We'd love to hear from you. Reach out to us for any questions or collaborations.</p>
                </div>
                <div class="contact-info">
                    <div class="contact-grid">
                        <div class="contact-item">
                            <i class="fas fa-envelope"></i>
                            <div>
                                <h4>Email</h4>
                                <p>hello@ssc-community.com</p>
                            </div>
                        </div>
                        <div class="contact-item">
                            <i class="fas fa-phone"></i>
                            <div>
                                <h4>Phone</h4>
                                <p>+1 (555) 123-4567</p>
                            </div>
                        </div>
                        <div class="contact-item">
                            <i class="fas fa-map-marker-alt"></i>
                            <div>
                                <h4>Address</h4>
                                <p>123 Tech Street, Innovation City, IC 12345</p>
                            </div>
                        </div>
                        <div class="contact-item">
                            <i class="fas fa-clock"></i>
                            <div>
                                <h4>Office Hours</h4>
                                <p>Monday - Friday: 9:00 AM - 6:00 PM</p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>
    </div>

    <!-- Footer -->
        <%@ include file="footer.jsp" %>
    
</body>
</html>
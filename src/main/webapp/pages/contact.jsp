<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/styles.css">

<!-- NAVBAR -->
<div class="navbar">
    <div><b>🛒 E-Commerce</b></div>
    <div>
        <a href="<%= request.getContextPath() %>/index.jsp">Home</a>
        <a href="about.jsp">About</a>
        <a href="contact.jsp">Contact</a>
    </div>
</div>

<div class="container">

    <h2 class="page-title">📞 Contact Us</h2>

    <div class="contact-card">

        <form class="contact-form">

            <input type="text" placeholder="Your Name" required>

            <input type="email" placeholder="Your Email" required>

            <textarea placeholder="Your Message" rows="5" required></textarea>

            <button type="submit">Send Message</button>

        </form>

        <div class="contact-info">
            <h3>📍 Our Details</h3>
            <p>Email: support@ecommerce.com</p>
            <p>Phone: +91 9876543210</p>
            <p>Location: India</p>
        </div>

    </div>

</div>
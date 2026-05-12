package servlet;

import util.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class AddStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head>");
        out.println("<title>Add Student</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head>");

        // ===== BODY =====
        out.println("<body class='dashboard-body'>");

        // ===== NAVBAR =====
        out.println("<div class='navbar'>");

        // LEFT → Dashboard
        out.println("<div class='nav-left'>");
        out.println("<a href='dashboard.html' class='dashboard-btn'>← Dashboard</a>");
        out.println("</div>");

        // RIGHT → Heading
        out.println("<div class='nav-right'>");
        out.println("<h2>Attendance System</h2>");
        out.println("</div>");

        out.println("</div>");
        // ===== CENTER WRAPPER =====
        out.println("<div class='form-wrapper' style='margin-top:80px;'>");

        // ===== FORM =====
        out.println("<div class='container'>");
        out.println("<h2>Add Student</h2>");

        out.println("<form action='AddStudentServlet' method='post'>");

        out.println("<div class='form-group'>");
        out.println("<label>Name</label>");
        out.println("<input type='text' name='name' required>");
        out.println("</div>");

        out.println("<div class='form-group'>");
        out.println("<label>Email</label>");
        out.println("<input type='email' name='email' required>");
        out.println("</div>");

        out.println("<div class='form-group'>");
        out.println("<label>Enrollment</label>");
        out.println("<input type='text' name='enrollment' required>");
        out.println("</div>");

        out.println("<div class='form-group'>");
        out.println("<label>Course</label>");
        out.println("<input type='text' name='course' required>");
        out.println("</div>");

        out.println("<div class='form-group'>");
        out.println("<label>Password</label>");
        out.println("<input type='password' name='password' required>");
        out.println("</div>");

        out.println("<button type='submit' class='btn'>Add Student</button>");
        out.println("</form>");

        out.println("</div>"); // container
        out.println("</div>"); // form-wrapper

        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String enrollment = request.getParameter("enrollment");
        String course = request.getParameter("course");
        String password = request.getParameter("password");

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name,email,enrollment,course,password) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, enrollment);
            ps.setString(4, course);
            ps.setString(5, password);

            ps.executeUpdate();

            response.sendRedirect("dashboard.html");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package servlet;

import util.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class ViewStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head>");
        out.println("<title>View Students</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head><body class='dashboard-body'>");

        // ===== TOP NAVBAR =====
        out.println("<div class='navbar'>");

        // LEFT SIDE → Dashboard Button
        out.println("<div class='nav-left'>");
        out.println("<a href='dashboard.html' class='dashboard-btn'>← Dashboard</a>");
        out.println("</div>");

        // RIGHT SIDE → Heading
        out.println("<div class='nav-right'>");
        out.println("<h2>Attendance System</h2>");
        out.println("</div>");

        out.println("</div>");

        // ===== CONTENT =====
        out.println("<div class='dashboard-container' style='margin-top:80px;'>");

        out.println("<h1>Student List</h1>");

        // 👉 spacing wrapper
        out.println("<div class='table-container'>");

        out.println("<table class='custom-table'>");

        out.println("<tr>");
        out.println("<th>No</th>");
        out.println("<th>Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Enrollment</th>");
        out.println("<th>Course</th>");
        out.println("<th>Actions</th>");
        out.println("</tr>");

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            int count = 1;  // ⭐ SERIAL NUMBER

            while (rs.next()) {

                int id = rs.getInt("id");

                out.println("<tr>");
                out.println("<td>" + count++ + "</td>"); // ⭐ FIXED NUMBERING
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("enrollment") + "</td>");
                out.println("<td>" + rs.getString("course") + "</td>");

                out.println("<td>");
                out.println("<a href='EditStudentServlet?id=" + id + "'>Edit</a> | ");
                out.println("<a href='DeleteStudentServlet?id=" + id + "'>Delete</a>");
                out.println("</td>");

                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        out.println("</table>");
        out.println("</div>"); // table-container
        out.println("</div>"); // dashboard-container

        out.println("</body></html>");
    }
}

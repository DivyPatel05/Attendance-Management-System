package servlet;

import util.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class MarkAttendanceServlet extends HttpServlet {

    // ===== SHOW FORM =====
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head>");
        out.println("<title>Mark Attendance</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head>");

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

        // ===== MAIN CONTAINER =====
        out.println("<div class='form-wrapper' style='margin-top:80px;'>");
        out.println("<div class='container'>");

        out.println("<h2>Mark Student Attendance</h2>");

        out.println("<form action='MarkAttendanceServlet' method='post'>");

        // DATE
        out.println("<div class='form-group'>");
        out.println("<label>Select Date</label>");
        out.println("<input type='date' name='date' required>");
        out.println("</div>");

        // TABLE START
        out.println("<table>");
        out.println("<tr>");
        out.println("<th>No</th>");
        out.println("<th>Name</th>");
        out.println("<th>Course</th>");
        out.println("<th>Present</th>");
        out.println("<th>Absent</th>");
        out.println("</tr>");

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            int i = 1;

            while (rs.next()) {

                int id = rs.getInt("id");

                out.println("<tr>");
                out.println("<td>" + i++ + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("course") + "</td>");

                // RADIO BUTTONS
                out.println("<td><input type='radio' name='status_" + id + "' value='Present' required></td>");
                out.println("<td><input type='radio' name='status_" + id + "' value='Absent'></td>");

                // hidden student id
                out.println("<input type='hidden' name='studentId' value='" + id + "'>");

                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        out.println("</table>");

        out.println("<br>");
        out.println("<button type='submit' class='btn'>Submit Attendance</button>");

        out.println("</form>");
        out.println("</div>");
        out.println("</div>");

        out.println("</body></html>");
    }

    // ===== SAVE DATA =====
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String date = request.getParameter("date");

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT id FROM students");

            while (rs.next()) {

                int studentId = rs.getInt("id");

                String status = request.getParameter("status_" + studentId);

                if (status != null) {

                    String query = "INSERT INTO attendance (student_id, date, status) VALUES (?, ?, ?) "
                            + "ON DUPLICATE KEY UPDATE status=?";
                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setInt(1, studentId);
                    ps.setString(2, date);
                    ps.setString(3, status);
                    ps.setString(4, status); // important

                    ps.executeUpdate();
                }
            }

            response.sendRedirect("dashboard.html");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

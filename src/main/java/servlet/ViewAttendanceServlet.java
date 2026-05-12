package servlet;

import util.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class ViewAttendanceServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String selectedDate = request.getParameter("date");

        out.println("<html><head>");
        out.println("<title>View Attendance</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head><body class='dashboard-body'>");

        // ===== NAVBAR =====
        out.println("<div class='navbar'>");

        out.println("<div class='nav-left'>");
        out.println("<a href='dashboard.html' class='dashboard-btn'>← Dashboard</a>");
        out.println("</div>");

        out.println("<div class='nav-right'>");
        out.println("<h2>Attendance System</h2>");
        out.println("</div>");

        out.println("</div>");

        // ===== MAIN CONTAINER =====
        out.println("<div class='dashboard-container' style='margin-top:80px;'>");
        out.println("<h1>Attendance Records</h1>");

        // ===== FILTER BOX =====
        out.println("<div class='filter-box'>");
        out.println("<form method='get' action='ViewAttendanceServlet'>");

        out.println("<h3>Select Date to Filter</h3>");
        out.println("<input type='date' name='date' class='filter-date'>");

        out.println("<br><br>");

        out.println("<button class='btn filter-btn'>Filter</button>");
        out.println("<a href='ViewAttendanceServlet' class='clear-btn'>Clear</a>");

        out.println("</form>");
        out.println("</div>");

        // ===== SHOWING DATE =====
        if (selectedDate != null && !selectedDate.isEmpty()) {
            out.println("<p class='filter-info'>Showing attendance for: <b>" + selectedDate + "</b></p>");
        }

        // ===== SUMMARY =====
        int presentCount = 0;
        int absentCount = 0;

        if (selectedDate != null && !selectedDate.isEmpty()) {
            try {
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();

                String summaryQuery = "SELECT status, COUNT(*) as count "
                        + "FROM attendance WHERE date = '" + selectedDate + "' GROUP BY status";

                ResultSet rsSummary = st.executeQuery(summaryQuery);

                while (rsSummary.next()) {
                    String stt = rsSummary.getString("status");

                    if (stt.equalsIgnoreCase("Present")) {
                        presentCount = rsSummary.getInt("count");
                    } else {
                        absentCount = rsSummary.getInt("count");
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            out.println("<div class='summary-box'>");
            out.println("<h3>Attendance Summary</h3>");
            out.println("<p class='present-count'>✔ Present: " + presentCount + "</p>");
            out.println("<p class='absent-count'>✖ Absent: " + absentCount + "</p>");
            out.println("</div>");
        }

        // ===== TABLE =====
        out.println("<div class='table-container'>");
        out.println("<table class='custom-table'>");

        out.println("<tr>");
        out.println("<th>No</th>");
        out.println("<th>Student Name</th>");
        out.println("<th>Course</th>");
        out.println("<th>Date</th>");
        out.println("<th>Status</th>");
        out.println("</tr>");

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            String query;

            if (selectedDate != null && !selectedDate.isEmpty()) {
                query = "SELECT a.id, s.name, s.course, a.date, a.status "
                        + "FROM attendance a JOIN students s ON a.student_id = s.id "
                        + "WHERE a.date = '" + selectedDate + "'";
            } else {
                query = "SELECT a.id, s.name, s.course, a.date, a.status "
                        + "FROM attendance a JOIN students s ON a.student_id = s.id";
            }

            ResultSet rs = st.executeQuery(query);
            int count = 1;

            while (rs.next()) {

                int id = rs.getInt("id");
                String status = rs.getString("status");

                out.println("<tr>");
                out.println("<td>" + count++ + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("course") + "</td>");
                out.println("<td>" + rs.getString("date") + "</td>");

                // ✅ INLINE EDIT DROPDOWN FOR BOTH
                out.println("<td>");
                out.println("<form method='post' action='UpdateAttendanceServlet'>");

                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<input type='hidden' name='date' value='" + (selectedDate != null ? selectedDate : "") + "'>");

                out.println("<select name='status' onchange='this.form.submit()'>");

                if (status.equalsIgnoreCase("Present")) {
                    out.println("<option value='Present' selected>Present</option>");
                    out.println("<option value='Absent'>Absent</option>");
                } else {
                    out.println("<option value='Present'>Present</option>");
                    out.println("<option value='Absent' selected>Absent</option>");
                }

                out.println("</select>");
                out.println("</form>");
                out.println("</td>");

                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        out.println("</table>");
        out.println("</div>");

        out.println("</div>");
        out.println("</body></html>");
    }
}
package servlet;

import util.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class StudentAttendanceServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect("login.html");
            return;
        }

        int studentId = (int) session.getAttribute("studentId");
        String studentName = (String) session.getAttribute("studentName");

        String selectedDate = request.getParameter("date");

        out.println("<html><head>");
        out.println("<title>My Attendance</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head><body class='dashboard-body'>");

        // ===== NAVBAR =====
        out.println("<div class='navbar'>");

        out.println("<div class='nav-left'>");
        out.println("<a href='login.html' class='dashboard-btn'>Logout</a>");
        out.println("</div>");

        out.println("<div class='nav-right'>");
        out.println("<h2>Welcome, " + studentName + "</h2>");
        out.println("</div>");

        out.println("</div>");

        // ===== MAIN =====
        out.println("<div class='dashboard-container' style='margin-top:80px;'>");
        out.println("<h1>My Attendance Records</h1>");

        // ===== TOP SECTION (FILTER + PERCENTAGE) =====
        out.println("<div class='top-section'>");

        // ===== FILTER BOX =====
        out.println("<div class='filter-box'>");

        out.println("<form method='get' action='StudentAttendanceServlet' class='filter-form'>");

        out.println("<h3>Select Date</h3>");
        out.println("<input type='date' name='date' class='filter-date'>");

        out.println("<br>");

        out.println("<div class='filter-actions'>");
        out.println("<button class='btn filter-btn'>Filter</button>");
        out.println("<a href='StudentAttendanceServlet' class='clear-btn'>Clear</a>");
        out.println("</div>");

        out.println("</form>");
        out.println("</div>");

        // ===== ATTENDANCE CALCULATION =====
        int total = 0;
        int present = 0;
        int percentage = 0;

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            String totalQuery = "SELECT COUNT(*) as total FROM attendance WHERE student_id=" + studentId;
            ResultSet rsTotal = st.executeQuery(totalQuery);

            if (rsTotal.next()) {
                total = rsTotal.getInt("total");
            }

            String presentQuery = "SELECT COUNT(*) as present FROM attendance WHERE student_id=" + studentId + " AND status='Present'";
            ResultSet rsPresent = st.executeQuery(presentQuery);

            if (rsPresent.next()) {
                present = rsPresent.getInt("present");
            }

            if (total > 0) {
                percentage = (present * 100) / total;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // ===== PERCENTAGE BOX =====
        out.println("<div class='summary-box'>");
        out.println("<h3>Attendance Summary</h3>");
        out.println("<p>Total Classes: " + total + "</p>");
        out.println("<p class='present-count'>Present: " + present + "</p>");
        out.println("<p class='absent-count'>Absent: " + (total - present) + "</p>");
        out.println("<p><b>Attendance: " + percentage + "%</b></p>");
        out.println("</div>");

        out.println("</div>"); // top-section

        // ===== DATE INFO =====
        if (selectedDate != null && !selectedDate.isEmpty()) {
            out.println("<p class='filter-info'>Showing attendance for: <b>" + selectedDate + "</b></p>");
        }

        // ===== TABLE =====
        out.println("<div class='table-container'>");
        out.println("<table class='custom-table'>");

        out.println("<tr>");
        out.println("<th>No</th>");
        out.println("<th>Date</th>");
        out.println("<th>Status</th>");
        out.println("</tr>");

        try {
            Connection con = DBConnection.getConnection();

            String query;

            if (selectedDate != null && !selectedDate.isEmpty()) {
                query = "SELECT * FROM attendance WHERE student_id=" + studentId +
                        " AND date='" + selectedDate + "'";
            } else {
                query = "SELECT * FROM attendance WHERE student_id=" + studentId;
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            int count = 1;

            while (rs.next()) {

                out.println("<tr>");
                out.println("<td>" + count++ + "</td>");
                out.println("<td>" + rs.getString("date") + "</td>");

                String status = rs.getString("status");

                if (status.equalsIgnoreCase("Present")) {
                    out.println("<td><span class='status present'>Present</span></td>");
                } else {
                    out.println("<td><span class='status absent'>Absent</span></td>");
                }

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
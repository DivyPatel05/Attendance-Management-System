package servlet;

import util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class UpdateAttendanceServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String status = request.getParameter("status");
        String date = request.getParameter("date");

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE attendance SET status=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();

            // ✅ KEEP FILTER AFTER UPDATE
            if (date != null && !date.isEmpty()) {
                response.sendRedirect("ViewAttendanceServlet?date=" + date);
            } else {
                response.sendRedirect("ViewAttendanceServlet");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
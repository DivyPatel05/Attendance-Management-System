package servlet;

import util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email").trim();
        String password = request.getParameter("password").trim();
        String role = request.getParameter("role").trim();

        try {
            Connection con = DBConnection.getConnection();

            // ===== ADMIN LOGIN =====
            if (role.equalsIgnoreCase("admin")) {

                if (email.equals("divy123@gmail.com") && password.equals("divy123")) {
                    response.sendRedirect("dashboard.html");
                } else {
                    response.getWriter().println("Invalid Admin Credentials");
                }
            } // ===== STUDENT LOGIN =====
            else if (role.equalsIgnoreCase("student")) {

                String query = "SELECT * FROM students WHERE email=? AND password=?";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, email);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    // 🔥 STEP 1: CREATE SESSION
                    HttpSession session = request.getSession();

                    // 🔥 STEP 2: STORE STUDENT ID
                    session.setAttribute("studentId", rs.getInt("id"));
                    session.setAttribute("studentName", rs.getString("name"));

                    // 🔥 STEP 3: REDIRECT TO STUDENT PAGE
                    response.sendRedirect("StudentAttendanceServlet");

                } else {
                    response.getWriter().println("Invalid Student Credentials");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

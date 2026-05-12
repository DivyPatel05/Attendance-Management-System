package servlet;

import util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get data from form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String enrollment = request.getParameter("enrollment");
        String course = request.getParameter("course");
        String password = request.getParameter("password");

        try {
            // 2. Get DB connection
            Connection con = DBConnection.getConnection();

            // 3. Insert query
            String query = "INSERT INTO students(name,email,enrollment,course,password) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, enrollment);
            ps.setString(4, course);
            ps.setString(5, password);

            // 4. Execute
            ps.executeUpdate();

            // 5. Redirect to login
            response.sendRedirect("login.html");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
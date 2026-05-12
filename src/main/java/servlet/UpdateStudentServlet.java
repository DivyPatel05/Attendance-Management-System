package servlet;

import util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class UpdateStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String enrollment = request.getParameter("enrollment");
        String course = request.getParameter("course");

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE students SET name=?, email=?, enrollment=?, course=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, enrollment);
            ps.setString(4, course);
            ps.setInt(5, id);

            ps.executeUpdate();

            // Redirect back to student list
            response.sendRedirect("ViewStudentServlet");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
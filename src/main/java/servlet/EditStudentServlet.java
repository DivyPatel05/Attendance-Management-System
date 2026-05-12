package servlet;

import util.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class EditStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                out.println("<html><head>");
                out.println("<title>Edit Student</title>");
                out.println("<link rel='stylesheet' href='style.css'>");
                out.println("</head>");

                // ✅ USE DASHBOARD BACKGROUND
                out.println("<body class='dashboard-body'>");

                // ✅ CENTER ALIGN LIKE OTHER MODULES
                out.println("<div class='form-wrapper'>");

                out.println("<div class='container'>");
                out.println("<h2>Edit Student</h2>");

                out.println("<form action='UpdateStudentServlet' method='post'>");

                out.println("<input type='hidden' name='id' value='" + id + "'>");

                out.println("<div class='form-group'>");
                out.println("<label>Name</label>");
                out.println("<input type='text' name='name' value='" + rs.getString("name") + "'>");
                out.println("</div>");

                out.println("<div class='form-group'>");
                out.println("<label>Email</label>");
                out.println("<input type='email' name='email' value='" + rs.getString("email") + "'>");
                out.println("</div>");

                out.println("<div class='form-group'>");
                out.println("<label>Enrollment</label>");
                out.println("<input type='text' name='enrollment' value='" + rs.getString("enrollment") + "'>");
                out.println("</div>");

                out.println("<div class='form-group'>");
                out.println("<label>Course</label>");
                out.println("<input type='text' name='course' value='" + rs.getString("course") + "'>");
                out.println("</div>");

                out.println("<button type='submit' class='btn'>Update</button>");

                out.println("</form>");
                out.println("</div>"); // container
                out.println("</div>"); // form-wrapper

                out.println("</body></html>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
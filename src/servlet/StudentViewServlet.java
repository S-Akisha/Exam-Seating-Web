
package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.DBConnection;

@WebServlet("/StudentViewServlet")
public class StudentViewServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Student Details</title>");

        out.println("<style>");
        out.println("body { font-family:Arial; background:#f2f4f8; text-align:center; }");
        out.println(".container { width:90%; margin:40px auto; background:white; padding:25px; border-radius:10px; }");
        out.println("table { width:100%; border-collapse:collapse; margin-top:20px; }");
        out.println("th { background:#2466b2; color:white; padding:12px; }");
        out.println("td { padding:10px; border:1px solid #ddd; }");
        out.println("tr:nth-child(even) { background:#f2f4f8; }");
        out.println(".message { color:green; font-weight:bold; margin:15px; }");
        out.println(".error { color:red; font-weight:bold; margin:15px; }");
        out.println("a { display:inline-block; padding:10px 20px; margin:15px; background:#2466b2; color:white; text-decoration:none; border-radius:5px; }");
        out.println("</style>");

        out.println("</head><body>");
        out.println("<div class='container'>");

        out.println("<h1>STUDENT DETAILS</h1>");

        String added = request.getParameter("added");
        String updated = request.getParameter("updated");
        String deleted = request.getParameter("deleted");

        if ("1".equals(added)) {
            out.println("<p class='message'>Student Added Successfully!</p>");
        }

        if ("1".equals(updated)) {
            out.println("<p class='message'>Student Updated Successfully!</p>");
        }

        if ("1".equals(deleted)) {
            out.println("<p class='message'>Student Deleted Successfully!</p>");
        }

        out.println("<table>");
        out.println("<tr>");
        out.println("<th>Student ID</th>");
        out.println("<th>Register Number</th>");
        out.println("<th>Student Name</th>");
        out.println("<th>Department</th>");
        out.println("<th>Year</th>");
        out.println("<th>Section</th>");
        out.println("</tr>");

        boolean found = false;

        try {
            String sql = "SELECT * FROM students ORDER BY student_id";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    found = true;

                    out.println("<tr>");
                    out.println("<td>" + rs.getInt("student_id") + "</td>");
                    out.println("<td>" + rs.getInt("register_no") + "</td>");
                    out.println("<td>" + rs.getString("student_name") + "</td>");
                    out.println("<td>" + rs.getString("department") + "</td>");
                    out.println("<td>" + rs.getString("year") + "</td>");
                    out.println("<td>" + rs.getString("section") + "</td>");
                    out.println("</tr>");
                }
            }

            if (!found) {
                out.println("<tr><td colspan='6'>No Student Records Found</td></tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<tr><td colspan='6' class='error'>Unable to load student records</td></tr>");
        }

        out.println("</table>");

        out.println("<a href='student.html'>Back to Student Management</a>");
        out.println("<a href='dashboard.html'>Back to Dashboard</a>");

        out.println("</div></body></html>");
    }
}

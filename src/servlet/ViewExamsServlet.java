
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

@WebServlet("/ViewExamsServlet")
public class ViewExamsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Exam Details</title>");
        out.println("<style>");
        out.println("body { font-family:Arial; background:#f2f4f8; text-align:center; }");
        out.println(".container { width:95%; margin:40px auto; padding:25px; background:white; border-radius:10px; }");
        out.println("table { width:100%; border-collapse:collapse; margin-top:20px; }");
        out.println("th { background:#2466b2; color:white; padding:12px; }");
        out.println("td { padding:10px; border:1px solid #ddd; }");
        out.println("tr:nth-child(even) { background:#f2f4f8; }");
        out.println(".message { color:green; font-weight:bold; margin:15px; }");
        out.println(".error { color:red; font-weight:bold; }");
        out.println("a { display:inline-block; padding:10px 20px; margin:15px; background:#2466b2; color:white; text-decoration:none; border-radius:5px; }");
        out.println("</style></head><body>");

        out.println("<div class='container'>");
        out.println("<h1>EXAM DETAILS</h1>");

        String added = request.getParameter("added");
        String updated = request.getParameter("updated");
        String deleted = request.getParameter("deleted");

        if ("1".equals(added)) {
            out.println("<p class='message'>Exam Added Successfully!</p>");
        }

        if ("1".equals(updated)) {
            out.println("<p class='message'>Exam Updated Successfully!</p>");
        }

        if ("1".equals(deleted)) {
            out.println("<p class='message'>Exam Deleted Successfully!</p>");
        }

        out.println("<table>");
        out.println("<tr><th>Exam ID</th><th>Exam Name</th>");
        out.println("<th>Subject Code</th><th>Subject Name</th>");
        out.println("<th>Department</th><th>Year</th>");
        out.println("<th>Exam Date</th><th>Session</th></tr>");

        boolean found = false;

        try {
            String sql = "SELECT * FROM exams ORDER BY exam_id";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    found = true;

                    out.println("<tr>");
                    out.println("<td>" + rs.getInt("exam_id") + "</td>");
                    out.println("<td>" + rs.getString("exam_name") + "</td>");
                    out.println("<td>" + rs.getString("subject_code") + "</td>");
                    out.println("<td>" + rs.getString("subject_name") + "</td>");
                    out.println("<td>" + rs.getString("department") + "</td>");
                    out.println("<td>" + rs.getString("year") + "</td>");
                    out.println("<td>" + rs.getDate("exam_date") + "</td>");
                    out.println("<td>" + rs.getString("session") + "</td>");
                    out.println("</tr>");
                }
            }

            if (!found) {
                out.println("<tr><td colspan='8'>No Exam Records Found</td></tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<tr><td colspan='8' class='error'>Unable to load exam details</td></tr>");
        }

        out.println("</table>");
        out.println("<a href='exam.html'>Back to Exam Management</a>");
        out.println("<a href='dashboard.html'>Back to Dashboard</a>");
        out.println("</div></body></html>");
    }
}

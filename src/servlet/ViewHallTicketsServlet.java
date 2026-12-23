
package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.DBConnection;

@WebServlet("/ViewHallTicketsServlet")
public class ViewHallTicketsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Hall Ticket Details</title>");
        out.println("<style>");
        out.println("body { font-family:Arial; background:#f2f4f8; text-align:center; }");
        out.println(".container { width:95%; margin:40px auto; padding:25px; background:white; border-radius:10px; }");
        out.println("table { width:100%; border-collapse:collapse; margin-top:20px; }");
        out.println("th { background:#2466b2; color:white; padding:12px; }");
        out.println("td { padding:10px; border:1px solid #ddd; }");
        out.println("tr:nth-child(even) { background:#f2f4f8; }");
        out.println("a { display:inline-block; padding:10px 20px; margin:15px; background:#2466b2; color:white; text-decoration:none; border-radius:5px; }");
        out.println("</style></head><body>");

        out.println("<div class='container'>");
        out.println("<h1>GENERATED HALL TICKETS</h1>");

        if ("1".equals(request.getParameter("generated"))) {
            out.println("<p style='color:green;'>Hall Ticket Generated Successfully!</p>");
        }

        out.println("<table>");
        out.println("<tr>");
        out.println("<th>Ticket ID</th>");
        out.println("<th>Register Number</th>");
        out.println("<th>Student Name</th>");
        out.println("<th>Department</th>");
        out.println("<th>Exam Name</th>");
        out.println("<th>Exam Date</th>");
        out.println("<th>Session</th>");
        out.println("<th>Room Number</th>");
        out.println("<th>Seat Number</th>");
        out.println("</tr>");

        boolean found = false;

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM hall_ticket")) {

            while (rs.next()) {

                found = true;

                out.println("<tr>");
                out.println("<td>" + rs.getInt("ticket_id") + "</td>");
                out.println("<td>" + rs.getString("register_no") + "</td>");
                out.println("<td>" + rs.getString("student_name") + "</td>");
                out.println("<td>" + rs.getString("department") + "</td>");
                out.println("<td>" + rs.getString("exam_name") + "</td>");
                out.println("<td>" + rs.getDate("exam_date") + "</td>");
                out.println("<td>" + rs.getString("session") + "</td>");
                out.println("<td>" + rs.getString("room_number") + "</td>");
                out.println("<td>" + rs.getString("seat_number") + "</td>");
                out.println("</tr>");
            }

            if (!found) {
                out.println("<tr><td colspan='9'>No Hall Tickets Available</td></tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<tr><td colspan='9'>Unable to load hall ticket details</td></tr>");
        }

        out.println("</table>");

        out.println("<a href='hallticket.html'>Back to Hall Ticket</a>");
        out.println("<a href='dashboard.html'>Back to Dashboard</a>");

        out.println("</div></body></html>");
    }
}


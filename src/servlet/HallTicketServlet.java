
package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.DBConnection;

@WebServlet("/HallTicketServlet")
public class HallTicketServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String ticketIdText = request.getParameter("ticket_id");
        String registerNo = request.getParameter("register_no");
        String studentName = request.getParameter("student_name");
        String department = request.getParameter("department");
        String examName = request.getParameter("exam_name");
        String examDate = request.getParameter("exam_date");
        String session = request.getParameter("session");
        String roomNumber = request.getParameter("room_number");
        String seatNumber = request.getParameter("seat_number");

        if (ticketIdText == null || ticketIdText.trim().isEmpty() ||
            registerNo == null || registerNo.trim().isEmpty() ||
            studentName == null || studentName.trim().isEmpty() ||
            department == null || department.trim().isEmpty() ||
            examName == null || examName.trim().isEmpty() ||
            examDate == null || examDate.trim().isEmpty() ||
            session == null || session.trim().isEmpty() ||
            roomNumber == null || roomNumber.trim().isEmpty() ||
            seatNumber == null || seatNumber.trim().isEmpty()) {

            response.sendRedirect("hallticket.html?error=empty");
            return;
        }

        try {
            int ticketId = Integer.parseInt(ticketIdText);

            String sql = "INSERT INTO hall_ticket "
                    + "(ticket_id, register_no, student_name, department, "
                    + "exam_name, exam_date, session, room_number, seat_number) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, ticketId);
                ps.setString(2, registerNo);
                ps.setString(3, studentName);
                ps.setString(4, department);
                ps.setString(5, examName);
                ps.setDate(6, Date.valueOf(examDate));
                ps.setString(7, session);
                ps.setString(8, roomNumber);
                ps.setString(9, seatNumber);

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect("ViewHallTicketsServlet?generated=1");
                } else {
                    response.sendRedirect("hallticket.html?error=1");
                }
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("hallticket.html?error=invalid");
        } catch (IllegalArgumentException e) {
            response.sendRedirect("hallticket.html?error=invaliddate");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("hallticket.html?error=database");
        }
    }
}

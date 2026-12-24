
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

@WebServlet("/SeatAllocationServlet")
public class SeatAllocationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String allocationIdText = request.getParameter("allocation_id");
        String registerNo = request.getParameter("register_no");
        String studentName = request.getParameter("student_name");
        String examName = request.getParameter("exam_name");
        String roomNumber = request.getParameter("room_number");
        String seatNumber = request.getParameter("seat_number");
        String examDate = request.getParameter("exam_date");

        if (allocationIdText == null || allocationIdText.trim().isEmpty() ||
            registerNo == null || registerNo.trim().isEmpty() ||
            studentName == null || studentName.trim().isEmpty() ||
            examName == null || examName.trim().isEmpty() ||
            roomNumber == null || roomNumber.trim().isEmpty() ||
            seatNumber == null || seatNumber.trim().isEmpty() ||
            examDate == null || examDate.trim().isEmpty()) {

            response.sendRedirect("seatallocation.html?error=empty");
            return;
        }

        try {
            int allocationId = Integer.parseInt(allocationIdText);

            String sql = "INSERT INTO seat_allocation "
                    + "(allocation_id, register_no, student_name, exam_name, "
                    + "room_number, seat_number, exam_date) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, allocationId);
                ps.setString(2, registerNo);
                ps.setString(3, studentName);
                ps.setString(4, examName);
                ps.setString(5, roomNumber);
                ps.setString(6, seatNumber);
                ps.setDate(7, Date.valueOf(examDate));

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect("ViewSeatAllocationServlet?added=1");
                } else {
                    response.sendRedirect("seatallocation.html?error=1");
                }
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("seatallocation.html?error=invalid");
        } catch (IllegalArgumentException e) {
            response.sendRedirect("seatallocation.html?error=invaliddate");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("seatallocation.html?error=database");
        }
    }
}

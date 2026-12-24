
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

@WebServlet("/UpdateSeatAllocationServlet")
public class UpdateSeatAllocationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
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

            response.sendRedirect("updateseatallocation.html?error=empty");
            return;
        }

        try {
            int allocationId = Integer.parseInt(allocationIdText);

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE seat_allocation SET register_no=?, student_name=?, exam_name=?, room_number=?, seat_number=?, exam_date=? WHERE allocation_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, registerNo);
            ps.setString(2, studentName);
            ps.setString(3, examName);
            ps.setString(4, roomNumber);
            ps.setString(5, seatNumber);
            ps.setDate(6, Date.valueOf(examDate));
            ps.setInt(7, allocationId);

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            if (result > 0) {
                response.sendRedirect("ViewSeatAllocationServlet?updated=1");
            } else {
                response.sendRedirect("updateseatallocation.html?error=notfound");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("updateseatallocation.html?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("updateseatallocation.html?error=database");
        }
    }
}
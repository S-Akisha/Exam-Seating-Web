
package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.DBConnection;

@WebServlet("/DeleteSeatAllocationServlet")
public class DeleteSeatAllocationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String allocationIdText = request.getParameter("allocation_id");

        if (allocationIdText == null || allocationIdText.trim().isEmpty()) {
            response.sendRedirect("deleteseatallocation.html?error=empty");
            return;
        }

        try {
            int allocationId = Integer.parseInt(allocationIdText);

            String sql = "DELETE FROM seat_allocation WHERE allocation_id=?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, allocationId);

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect("ViewSeatAllocationServlet?deleted=1");
                } else {
                    response.sendRedirect("deleteseatallocation.html?error=notfound");
                }
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("deleteseatallocation.html?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("deleteseatallocation.html?error=database");
        }
    }
}


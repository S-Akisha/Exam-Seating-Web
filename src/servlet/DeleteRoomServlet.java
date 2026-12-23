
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

@WebServlet("/DeleteRoomServlet")
public class DeleteRoomServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String roomIdText = request.getParameter("room_id");

        if (roomIdText == null || roomIdText.trim().isEmpty()) {
            response.sendRedirect("deleteroom.html?error=empty");
            return;
        }

        try {
            int roomId = Integer.parseInt(roomIdText);

            String sql = "DELETE FROM rooms WHERE room_id=?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, roomId);

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect("ViewRoomsServlet?deleted=1");
                } else {
                    response.sendRedirect("deleteroom.html?error=notfound");
                }
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("deleteroom.html?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("deleteroom.html?error=database");
        }
    }
}

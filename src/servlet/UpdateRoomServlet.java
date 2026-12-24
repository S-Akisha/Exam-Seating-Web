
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

@WebServlet("/UpdateRoomServlet")
public class UpdateRoomServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String roomIdText = request.getParameter("room_id");
        String roomNumber = request.getParameter("room_number");
        String capacityText = request.getParameter("capacity");
        String building = request.getParameter("building");
        String floorText = request.getParameter("floor");
        String department = request.getParameter("department");

        if (roomIdText == null || roomIdText.trim().isEmpty() ||
            roomNumber == null || roomNumber.trim().isEmpty() ||
            capacityText == null || capacityText.trim().isEmpty() ||
            building == null || building.trim().isEmpty() ||
            floorText == null || floorText.trim().isEmpty() ||
            department == null || department.trim().isEmpty()) {

            response.sendRedirect("updateroom.html?error=empty");
            return;
        }

        try {
            int roomId = Integer.parseInt(roomIdText);
            int capacity = Integer.parseInt(capacityText);
            int floor = Integer.parseInt(floorText);

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE rooms SET room_number=?, capacity=?, building=?, floor=?, department=? WHERE room_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, roomNumber);
            ps.setInt(2, capacity);
            ps.setString(3, building);
            ps.setInt(4, floor);
            ps.setString(5, department);
            ps.setInt(6, roomId);

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            if (result > 0) {
                response.sendRedirect("ViewRoomsServlet?updated=1");
            } else {
                response.sendRedirect("updateroom.html?error=notfound");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("updateroom.html?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("updateroom.html?error=database");
        }
    }
}

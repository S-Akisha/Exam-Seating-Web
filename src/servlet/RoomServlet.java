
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

@WebServlet("/RoomServlet")
public class RoomServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String roomNumber = request.getParameter("room_number");
        String building = request.getParameter("building");
        String floorText = request.getParameter("floor");
        String capacityText = request.getParameter("capacity");
        String department = request.getParameter("department");

        if (roomNumber == null || roomNumber.trim().isEmpty() ||
            building == null || building.trim().isEmpty() ||
            floorText == null || floorText.trim().isEmpty() ||
            capacityText == null || capacityText.trim().isEmpty() ||
            department == null || department.trim().isEmpty()) {

            response.sendRedirect("room.html?error=empty");
            return;
        }

        try {
            int floor = Integer.parseInt(floorText);
            int capacity = Integer.parseInt(capacityText);

            if (floor < 0 || capacity <= 0) {
                response.sendRedirect("room.html?error=invalid");
                return;
            }

            String sql = "INSERT INTO rooms "
                    + "(room_number, building, floor, capacity, department) "
                    + "VALUES (?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, roomNumber);
                ps.setString(2, building);
                ps.setInt(3, floor);
                ps.setInt(4, capacity);
                ps.setString(5, department);

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect("ViewRoomsServlet?added=1");
                } else {
                    response.sendRedirect("room.html?error=1");
                }
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("room.html?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("room.html?error=database");
        }
    }
}

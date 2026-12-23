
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

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String studentIdText = request.getParameter("student_id");

        if (studentIdText == null || studentIdText.trim().isEmpty()) {
            response.sendRedirect("deletestudent.html?error=empty");
            return;
        }

        try {
            int studentId = Integer.parseInt(studentIdText);

            String sql = "DELETE FROM students WHERE student_id=?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, studentId);

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect("StudentViewServlet?deleted=1");
                } else {
                    response.sendRedirect("deletestudent.html?error=notfound");
                }
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("deletestudent.html?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("deletestudent.html?error=database");
        }
    }
}


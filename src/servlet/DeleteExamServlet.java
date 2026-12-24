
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

@WebServlet("/DeleteExamServlet")
public class DeleteExamServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String examIdText = request.getParameter("exam_id");

        if (examIdText == null || examIdText.trim().isEmpty()) {
            response.sendRedirect("deleteexam.html?error=empty");
            return;
        }

        try {
            int examId = Integer.parseInt(examIdText);

            String sql = "DELETE FROM exams WHERE exam_id=?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, examId);

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect("ViewExamsServlet?deleted=1");
                } else {
                    response.sendRedirect("deleteexam.html?error=notfound");
                }
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("deleteexam.html?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("deleteexam.html?error=database");
        }
    }
}

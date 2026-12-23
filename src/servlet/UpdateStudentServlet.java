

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

@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String studentIdText = request.getParameter("student_id");
        String registerNoText = request.getParameter("register_no");

        String studentName = request.getParameter("student_name");
        String department = request.getParameter("department");
        String year = request.getParameter("year");
        String section = request.getParameter("section");

        // Check empty fields
        if (studentIdText == null || studentIdText.trim().isEmpty() ||
            registerNoText == null || registerNoText.trim().isEmpty() ||
            studentName == null || studentName.trim().isEmpty() ||
            department == null || department.trim().isEmpty() ||
            year == null || year.trim().isEmpty() ||
            section == null || section.trim().isEmpty()) {

            response.sendRedirect("updatestudent.html?error=empty");
            return;
        }

        try {
            int studentId = Integer.parseInt(studentIdText);
            int registerNo = Integer.parseInt(registerNoText);

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE students SET register_no=?, student_name=?, department=?, year=?, section=? WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, registerNo);
            ps.setString(2, studentName);
            ps.setString(3, department);
            ps.setString(4, year);
            ps.setString(5, section);
            ps.setInt(6, studentId);

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            if (result > 0) {
                response.sendRedirect("StudentViewServlet?updated=1");
            } else {
                response.sendRedirect("updatestudent.html?error=notfound");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("updatestudent.html?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("updatestudent.html?error=database");
        }
    }
}

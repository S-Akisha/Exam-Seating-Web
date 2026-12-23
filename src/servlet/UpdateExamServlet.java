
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

@WebServlet("/UpdateExamServlet")
public class UpdateExamServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String examIdText = request.getParameter("exam_id");
        String examName = request.getParameter("exam_name");
        String subjectCode = request.getParameter("subject_code");
        String subjectName = request.getParameter("subject_name");
        String department = request.getParameter("department");
        String year = request.getParameter("year");
        String examDate = request.getParameter("exam_date");
        String session = request.getParameter("session");

        if (examIdText == null || examIdText.trim().isEmpty() ||
            examName == null || examName.trim().isEmpty() ||
            subjectCode == null || subjectCode.trim().isEmpty() ||
            subjectName == null || subjectName.trim().isEmpty() ||
            department == null || department.trim().isEmpty() ||
            year == null || year.trim().isEmpty() ||
            examDate == null || examDate.trim().isEmpty() ||
            session == null || session.trim().isEmpty()) {

            response.sendRedirect("updateexam.html?error=empty");
            return;
        }

        try {
            int examId = Integer.parseInt(examIdText);

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE exams SET exam_name=?, subject_code=?, "
                    + "subject_name=?, department=?, year=?, exam_date=?, "
                    + "session=? WHERE exam_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, examName);
            ps.setString(2, subjectCode);
            ps.setString(3, subjectName);
            ps.setString(4, department);
            ps.setString(5, year);
            ps.setDate(6, Date.valueOf(examDate));
            ps.setString(7, session);
            ps.setInt(8, examId);

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            if (result > 0) {
                response.sendRedirect("ViewExamsServlet?updated=1");
            } else {
                response.sendRedirect("updateexam.html?error=notfound");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("updateexam.html?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("updateexam.html?error=database");
        }
    }
}

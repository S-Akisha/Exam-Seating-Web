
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

@WebServlet("/ExamServlet")
public class ExamServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String examName = request.getParameter("exam_name");
        String subjectCode = request.getParameter("subject_code");
        String subjectName = request.getParameter("subject_name");
        String department = request.getParameter("department");
        String year = request.getParameter("year");
        String examDate = request.getParameter("exam_date");
        String session = request.getParameter("session");

        if (examName == null || examName.trim().isEmpty() ||
            subjectCode == null || subjectCode.trim().isEmpty() ||
            subjectName == null || subjectName.trim().isEmpty() ||
            department == null || department.trim().isEmpty() ||
            year == null || year.trim().isEmpty() ||
            examDate == null || examDate.trim().isEmpty() ||
            session == null || session.trim().isEmpty()) {

            response.sendRedirect("exam.html?error=empty");
            return;
        }

        try {
            String sql = "INSERT INTO exams "
                    + "(exam_name, subject_code, subject_name, department, year, exam_date, session) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, examName);
                ps.setString(2, subjectCode);
                ps.setString(3, subjectName);
                ps.setString(4, department);
                ps.setString(5, year);
                ps.setDate(6, Date.valueOf(examDate));
                ps.setString(7, session);

                int result = ps.executeUpdate();

                if (result > 0) {
                    response.sendRedirect("ViewExamsServlet?added=1");
                } else {
                    response.sendRedirect("exam.html?error=1");
                }
            }

        } catch (IllegalArgumentException e) {
            response.sendRedirect("exam.html?error=invaliddate");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("exam.html?error=database");
        }
    }
}

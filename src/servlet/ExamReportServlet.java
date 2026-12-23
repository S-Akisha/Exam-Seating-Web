
package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import database.DBConnection;

@WebServlet("/ExamReportServlet")
public class ExamReportServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String reportIdText = request.getParameter("report_id");
        String examIdText = request.getParameter("exam_id");

        if (reportIdText == null || reportIdText.trim().isEmpty() ||
            examIdText == null || examIdText.trim().isEmpty()) {

            response.sendRedirect("report.html?error=empty");
            return;
        }

        try {
            int reportId = Integer.parseInt(reportIdText);
            int examId = Integer.parseInt(examIdText);

            try (Connection con = DBConnection.getConnection()) {

                String checkSql = "SELECT exam_name, subject_code, "
                        + "department, year, exam_date "
                        + "FROM exams WHERE exam_id = ?";

                try (PreparedStatement check =
                        con.prepareStatement(checkSql)) {

                    check.setInt(1, examId);

                    try (ResultSet rs = check.executeQuery()) {

                        if (!rs.next()) {
                            response.sendRedirect(
                                "report.html?error=invalidexam");
                            return;
                        }

                        String examName = rs.getString("exam_name");
                        String subjectCode = rs.getString("subject_code");
                        String department = rs.getString("department");
                        String year = rs.getString("year");
                        java.sql.Date examDate =
                                rs.getDate("exam_date");

                        String insertSql = "INSERT INTO exam_report "
                                + "(report_id, exam_id, exam_name, "
                                + "subject_code, department, year, exam_date) "
                                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

                        try (PreparedStatement ps =
                                con.prepareStatement(insertSql)) {

                            ps.setInt(1, reportId);
                            ps.setInt(2, examId);
                            ps.setString(3, examName);
                            ps.setString(4, subjectCode);
                            ps.setString(5, department);
                            ps.setString(6, year);
                            ps.setDate(7, examDate);

                            int result = ps.executeUpdate();

                            if (result > 0) {
                                response.sendRedirect(
                                    "ViewExamReportServlet?generated=1");
                            } else {
                                response.sendRedirect(
                                    "report.html?error=1");
                            }
                        }
                    }
                }
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("report.html?error=invalid");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("report.html?error=database");
        }
    }
}

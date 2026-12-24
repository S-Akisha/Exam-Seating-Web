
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

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("STUDENT SERVLET CALLED");

        int registerNo = Integer.parseInt(
            request.getParameter("register_no")
        );

        String studentName = request.getParameter("student_name");
        String department = request.getParameter("department");
        String year = request.getParameter("year");
        String section = request.getParameter("section");

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students (register_no, student_name, department, year, section) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, registerNo);
            ps.setString(2, studentName);
            ps.setString(3, department);
            ps.setString(4, year);
            ps.setString(5, section);

            ps.executeUpdate();
            con.close();

            response.sendRedirect("student.html?success=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("student.html?error=1");
        }
    }
}

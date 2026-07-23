package com.sms.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewStudents")
public class ViewStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        StudentDAO dao = new StudentDAO();
        List<Student> students = dao.getAllStudents();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>View Students</title>");
        out.println("<style>");
        out.println("table{border-collapse:collapse;width:90%;margin:auto;}");
        out.println("th,td{border:1px solid black;padding:10px;text-align:center;}");
        out.println("th{background-color:#4CAF50;color:white;}");
        out.println("h2{text-align:center;}");
        out.println("a{text-decoration:none;}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h2>Student List</h2>");

        out.println("<table>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Phone</th>");
        out.println("<th>Course</th>");
        out.println("<th>Address</th>");
        out.println("<th>Date of Birth</th>");
        out.println("</tr>");

        if (students.isEmpty()) {

            out.println("<tr>");
            out.println("<td colspan='7'>No Students Found</td>");
            out.println("</tr>");

        } else {

            for (Student student : students) {

                out.println("<tr>");
                out.println("<td>" + student.getStudentId() + "</td>");
                out.println("<td>" + student.getName() + "</td>");
                out.println("<td>" + student.getEmail() + "</td>");
                out.println("<td>" + student.getPhone() + "</td>");
                out.println("<td>" + student.getCourse() + "</td>");
                out.println("<td>" + student.getAddress() + "</td>");
                out.println("<td>" + student.getDateOfBirth() + "</td>");
                out.println("</tr>");
            }
        }

        out.println("</table>");

        out.println("<br><div style='text-align:center;'>");
        out.println("<a href='dashboard'>Back to Dashboard</a>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
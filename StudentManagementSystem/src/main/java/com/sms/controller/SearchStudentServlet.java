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

@WebServlet("/searchStudent")
public class SearchStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String searchType = request.getParameter("searchType");
        String searchValue = request.getParameter("searchValue");

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Search Student</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h1>Student Management System</h1>");

        if (searchType.equals("id")) {

            int studentId = Integer.parseInt(searchValue);

            Student student = dao.searchStudentById(studentId);

            if (student != null) {

                out.println("<h2>Student Details</h2>");

                out.println("<table border='1'>");

                out.println("<tr>");
                out.println("<th>ID</th>");
                out.println("<th>Name</th>");
                out.println("<th>Email</th>");
                out.println("<th>Phone</th>");
                out.println("<th>Course</th>");
                out.println("<th>Address</th>");
                out.println("<th>Date of Birth</th>");
                out.println("</tr>");

                out.println("<tr>");
                out.println("<td>" + student.getStudentId() + "</td>");
                out.println("<td>" + student.getName() + "</td>");
                out.println("<td>" + student.getEmail() + "</td>");
                out.println("<td>" + student.getPhone() + "</td>");
                out.println("<td>" + student.getCourse() + "</td>");
                out.println("<td>" + student.getAddress() + "</td>");
                out.println("<td>" + student.getDateOfBirth() + "</td>");
                out.println("</tr>");

                out.println("</table>");

            } else {

                out.println("<h2 style='color:red;'>Student Not Found!</h2>");
            }

        } else {

            List<Student> list = dao.searchStudentByName(searchValue);

            if (list.isEmpty()) {

                out.println("<h2 style='color:red;'>No Students Found!</h2>");

            } else {

                out.println("<h2>Search Results</h2>");

                out.println("<table border='1'>");

                out.println("<tr>");
                out.println("<th>ID</th>");
                out.println("<th>Name</th>");
                out.println("<th>Email</th>");
                out.println("<th>Phone</th>");
                out.println("<th>Course</th>");
                out.println("<th>Address</th>");
                out.println("<th>Date of Birth</th>");
                out.println("</tr>");

                for (Student student : list) {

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

                out.println("</table>");
            }
        }

        out.println("<br><br>");
        out.println("<a href='searchStudent.html'>Search Again</a>");
        out.println("&nbsp;&nbsp;&nbsp;");
        out.println("<a href='dashboard'>Back to Dashboard</a>");

        out.println("</body>");
        out.println("</html>");
    }
}
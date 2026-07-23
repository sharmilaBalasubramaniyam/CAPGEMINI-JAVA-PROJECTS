package com.sms.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    StudentDAO dao = new StudentDAO();

    // Display student details for confirmation
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            int studentId = Integer.parseInt(request.getParameter("studentId"));

            // Correct method
            Student student = dao.searchStudentById(studentId);

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Delete Student</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<h1>Student Management System</h1>");

            if (student != null) {

                out.println("<h2>Confirm Delete</h2>");

                out.println("<table class='table'>");

                out.println("<tr><th>ID</th><td>" + student.getStudentId() + "</td></tr>");
                out.println("<tr><th>Name</th><td>" + student.getName() + "</td></tr>");
                out.println("<tr><th>Email</th><td>" + student.getEmail() + "</td></tr>");
                out.println("<tr><th>Phone</th><td>" + student.getPhone() + "</td></tr>");
                out.println("<tr><th>Course</th><td>" + student.getCourse() + "</td></tr>");
                out.println("<tr><th>Address</th><td>" + student.getAddress() + "</td></tr>");
                out.println("<tr><th>Date of Birth</th><td>" + student.getDateOfBirth() + "</td></tr>");

                out.println("</table>");

                out.println("<br>");

                out.println("<form action='deleteStudent' method='post'>");

                out.println("<input type='hidden' name='studentId' value='" + student.getStudentId() + "'>");

                out.println("<input type='submit' value='Delete Student'>");

                out.println("</form>");

                out.println("<br>");

                out.println("<a href='dashboard'>Cancel</a>");

            } else {

                out.println("<h2 style='color:red;'>Student Not Found!</h2>");

                out.println("<a href='deleteStudent.html'>Try Again</a>");
            }

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {

            out.println("<h2 style='color:red;'>Invalid Student ID!</h2>");
            out.println("<a href='deleteStudent.html'>Go Back</a>");

            e.printStackTrace();
        }
    }

    // Delete student
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            int studentId = Integer.parseInt(request.getParameter("studentId"));

            boolean deleted = dao.deleteStudent(studentId);

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Delete Student</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("<meta http-equiv='refresh' content='2;URL=dashboard'>");
            out.println("</head>");
            out.println("<body>");

            if (deleted) {

                out.println("<h2 style='color:green;'>Student Deleted Successfully!</h2>");

            } else {

                out.println("<h2 style='color:red;'>Failed to Delete Student!</h2>");
            }

            out.println("<p>Redirecting to Dashboard...</p>");

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {

            out.println("<h2 style='color:red;'>Something went wrong!</h2>");
            out.println("<a href='dashboard'>Back to Dashboard</a>");

            e.printStackTrace();
        }
    }
}
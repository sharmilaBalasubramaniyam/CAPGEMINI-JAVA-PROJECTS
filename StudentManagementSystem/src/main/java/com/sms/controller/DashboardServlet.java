package com.sms.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.sms.dao.StudentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        // Get statistics BEFORE printing HTML
        StudentDAO dao = new StudentDAO();

        int totalStudents = dao.getTotalStudents();
        int javaStudents = dao.getStudentCountByCourse("Java");
        int pythonStudents = dao.getStudentCountByCourse("Python");
        int aiStudents = dao.getStudentCountByCourse("AI");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");

        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Dashboard</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");

        out.println("<body>");

        out.println("<h1>Student Management System</h1>");

        out.println("<h2>Welcome, " + username + "</h2>");

        out.println("<div class='dashboard-card'>");
        out.println("<h2>Dashboard Statistics</h2>");

        out.println("<table class='stats-table'>");

        out.println("<tr><td>Total Students</td><td>" + totalStudents + "</td></tr>");
        out.println("<tr><td>Java Students</td><td>" + javaStudents + "</td></tr>");
        out.println("<tr><td>Python Students</td><td>" + pythonStudents + "</td></tr>");
        out.println("<tr><td>AI Students</td><td>" + aiStudents + "</td></tr>");

        out.println("</table>");
        out.println("</div>");

        out.println("<hr>");

        out.println("<h3>Dashboard Menu</h3>");

        out.println("<ul>");
        out.println("<li><a href='addStudent.html'>Add Student</a></li>");
        out.println("<li><a href='viewStudents'>View Students</a></li>");
        out.println("<li><a href='searchStudent.html'>Search Student</a></li>");
        out.println("<li><a href='updateStudent.html'>Update Student</a></li>");
        out.println("<li><a href='deleteStudent.html'>Delete Student</a></li>");
        out.println("<li><a href='logout'>Logout</a></li>");
        out.println("</ul>");

        out.println("</body>");
        out.println("</html>");
    }
}
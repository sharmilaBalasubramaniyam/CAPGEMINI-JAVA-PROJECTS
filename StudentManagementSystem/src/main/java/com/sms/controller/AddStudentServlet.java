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

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String course = request.getParameter("course");
        String address = request.getParameter("address");
        String dob = request.getParameter("dateOfBirth");

        // Name Validation
        if (!name.matches("[A-Za-z ]+")) {

            out.println("<h2>❌ Invalid Name</h2>");
            out.println("<a href='addStudent.html'>Go Back</a>");

            return;
        }

        // Phone Validation
        if (!phone.matches("\\d{10}")) {

            out.println("<h2>❌ Phone Number must contain exactly 10 digits.</h2>");
            out.println("<a href='addStudent.html'>Go Back</a>");

            return;
        }

        Student student = new Student();

        student.setName(name);
        student.setEmail(email);
        student.setPhone(phone);
        student.setCourse(course);
        student.setAddress(address);
        student.setDateOfBirth(dob);

        StudentDAO dao = new StudentDAO();

        if (dao.addStudent(student)) {

            out.println("<!DOCTYPE html>");

            out.println("<html>");

            out.println("<head>");

            out.println("<meta charset='UTF-8'>");

            out.println("<meta http-equiv='refresh' content='2;URL=dashboard'>");

            out.println("<link rel='stylesheet' href='css/style.css'>");

            out.println("<title>Success</title>");

            out.println("</head>");

            out.println("<body>");

            out.println("<h2>✅ Student Added Successfully!</h2>");

            out.println("<p>Redirecting to Dashboard...</p>");

            out.println("</body>");

            out.println("</html>");

        } else {

            out.println("<!DOCTYPE html>");

            out.println("<html>");

            out.println("<head>");

            out.println("<link rel='stylesheet' href='css/style.css'>");

            out.println("</head>");

            out.println("<body>");

            out.println("<h2>❌ Failed to Add Student!</h2>");

            out.println("<a href='addStudent.html'>Try Again</a>");

            out.println("</body>");

            out.println("</html>");
        }
    }
}
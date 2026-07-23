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

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Student student = new Student();

        student.setStudentId(Integer.parseInt(request.getParameter("studentId")));
        student.setName(request.getParameter("name"));
        student.setEmail(request.getParameter("email"));
        student.setPhone(request.getParameter("phone"));
        student.setCourse(request.getParameter("course"));
        student.setAddress(request.getParameter("address"));
        student.setDateOfBirth(request.getParameter("dateOfBirth"));

        StudentDAO dao = new StudentDAO();

        boolean status = dao.updateStudent(student);

        if (status) {
            out.println("<h2>Student Updated Successfully!</h2>");
        } else {
            out.println("<h2>Student Update Failed!</h2>");
        }

        out.println("<br><a href='dashboard'>Back to Dashboard</a>");
    }
}
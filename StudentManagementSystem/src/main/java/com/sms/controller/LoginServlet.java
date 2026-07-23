package com.sms.controller;

import java.io.IOException;

import com.sms.dao.UserDAO;
import com.sms.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Read username and password from login form
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Debug messages
        System.out.println("==================================");
        System.out.println("LoginServlet");
        System.out.println("Entered Username : " + username);
        System.out.println("Entered Password : " + password);

        // Create User object
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        // Validate login
        UserDAO dao = new UserDAO();
        boolean status = dao.validateUser(user);

        System.out.println("Login Status : " + status);
        System.out.println("==================================");

        if (status) {

            // Create Session
            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            // Redirect to Dashboard
            response.sendRedirect("dashboard");

        } else {

            response.setContentType("text/html");

            response.getWriter().println("<h2>Invalid Username or Password</h2>");
            response.getWriter().println("<a href='login.html'>Try Again</a>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Redirect GET requests to login page
        response.sendRedirect("login.html");
    }
}
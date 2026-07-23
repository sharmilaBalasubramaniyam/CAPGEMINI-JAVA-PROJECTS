package com.sms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.sms.model.User;
import com.sms.util.DBConnection;

public class UserDAO {

    private Connection con;

    // Constructor
    public UserDAO() {
        con = DBConnection.getConnection();
    }

    // Validate User Login
    public boolean validateUser(User user) {

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            // Remove unwanted spaces
            ps.setString(1, user.getUsername().trim());
            ps.setString(2, user.getPassword().trim());

            // Debug Messages
            System.out.println("========================================");
            System.out.println("Checking Login Credentials");
            System.out.println("Username : " + user.getUsername());
            System.out.println("Password : " + user.getPassword());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful");
                System.out.println("========================================");
                return true;
            } else {
                System.out.println("No Matching User Found");
                System.out.println("========================================");
            }

            rs.close();

        } catch (Exception e) {
            System.out.println("Exception in UserDAO:");
            e.printStackTrace();
        }

        return false;
    }
}
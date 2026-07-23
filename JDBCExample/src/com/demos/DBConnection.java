package com.demos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static Connection con;

    public static Connection getConnection() {

        try {

            if (con == null || con.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                con = DriverManager.getConnection(
                        "jdbc:mysql://127.0.0.1:3306/Students1",
                        "root",
                        "root");

                System.out.println("Database Connected Successfully...");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver Not Found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database Connection Failed.");
            e.printStackTrace();
        }

        return con;
    }
}
package com.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.ems.db.DBConnection;
import com.ems.model.Employee;

public class EmployeeDAO {

public void saveEmployee(Employee emp) {

    try {

        Connection con =
                DBConnection.getConnection();

        String query =
                "INSERT INTO employee VALUES(?,?,?,?,?,?,?)";

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(1, emp.getEmpId());
        ps.setString(2, emp.getEmpName());
        ps.setString(3, emp.getDepartment().toString());
        ps.setString(4, emp.getAddress().city());
        ps.setString(5, emp.getAddress().state());
        ps.setString(6, emp.getAddress().pincode());
        ps.setDouble(7, emp.calcSalary());

        ps.executeUpdate();

        System.out.println("Employee Saved Successfully");

        con.close();

    } catch (Exception e) {

        e.printStackTrace();
    }
}
}

package com.examples;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    PreparedStatement pst = null;

    public void insert(Employee e) {

        String qry = "INSERT INTO employee(id,name,designation,dob,doj,salary) VALUES(?,?,?,?,?,?)";

        try {
            Connection con = DBConnection.getConnection();

            pst = con.prepareStatement(qry);

            pst.setInt(1, e.getId());
            pst.setString(2, e.getName());
            pst.setString(3, e.getDesignation());
            pst.setDate(4, Date.valueOf(e.getDob()));
            pst.setDate(5, Date.valueOf(e.getDoj()));
            pst.setDouble(6, e.getSalary());

            int res = pst.executeUpdate();

            if (res > 0) {
                System.out.println("Employee Inserted Successfully");
            }

            con.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {

        String qry = "DELETE FROM employee WHERE id=?";

        try {
            Connection con = DBConnection.getConnection();

            pst = con.prepareStatement(qry);

            pst.setInt(1, id);

            int res = pst.executeUpdate();

            if (res > 0) {
                System.out.println("Employee Deleted Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

            pst.close();
            con.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updateEmployee(int id, Employee employee) {

        String qry = "UPDATE employee SET name=?,designation=?,dob=?,doj=?,salary=? WHERE id=?";

        try {
            Connection con = DBConnection.getConnection();

            pst = con.prepareStatement(qry);

            pst.setString(1, employee.getName());
            pst.setString(2, employee.getDesignation());
            pst.setDate(3, Date.valueOf(employee.getDob()));
            pst.setDate(4, Date.valueOf(employee.getDoj()));
            pst.setDouble(5, employee.getSalary());
            pst.setInt(6, id);

            int res = pst.executeUpdate();

            if (res > 0) {
                System.out.println("Employee Updated Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

            con.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public Employee retrieve(int id) {

        Employee emp = null;

        String qry = "SELECT * FROM employee WHERE id=?";

        try {
            Connection con = DBConnection.getConnection();

            pst = con.prepareStatement(qry);

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("designation"),
                        rs.getDate("dob").toLocalDate(),
                        rs.getDate("doj").toLocalDate(),
                        rs.getDouble("salary"));
            }

            rs.close();
            con.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return emp;
    }

    public List<Employee> retrieve() {

        List<Employee> emps = new ArrayList<>();

        String qry = "SELECT * FROM employee";

        try {
            Connection con = DBConnection.getConnection();

            pst = con.prepareStatement(qry);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Employee e = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("designation"),
                        rs.getDate("dob").toLocalDate(),
                        rs.getDate("doj").toLocalDate(),
                        rs.getDouble("salary"));

                emps.add(e);
            }

            rs.close();
            con.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return emps;
    }

    public List<Employee> retrieve(String designation) {

        List<Employee> emps = new ArrayList<>();

        String qry = "SELECT * FROM employee WHERE designation=?";

        try {
            Connection con = DBConnection.getConnection();

            pst = con.prepareStatement(qry);

            pst.setString(1, designation);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Employee e = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("designation"),
                        rs.getDate("dob").toLocalDate(),
                        rs.getDate("doj").toLocalDate(),
                        rs.getDouble("salary"));

                emps.add(e);
            }

            rs.close();
            con.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return emps;
    }
}
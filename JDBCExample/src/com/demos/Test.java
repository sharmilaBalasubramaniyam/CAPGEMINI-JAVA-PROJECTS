package com.demos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class Student {

    private int roll;
    private String name;
    private String course;
    private float percentage;

    public Student() {
    }

    public Student(int roll, String name, String course, float percentage) {
        this.roll = roll;
        this.name = name;
        this.course = course;
        this.percentage = percentage;
    }

    public int getRoll() {
        return roll;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public float getPercentage() {
        return percentage;
    }
}

class StudentDAO {

    Connection con;
    PreparedStatement pst;

    public StudentDAO() {
        con = DBConnection.getConnection();
    }

    // Insert
    public void storeStudent(Student student) {

        String qry = "INSERT INTO student(roll,name,course,percentage) VALUES(?,?,?,?)";

        try {

            pst = con.prepareStatement(qry);

            pst.setInt(1, student.getRoll());
            pst.setString(2, student.getName());
            pst.setString(3, student.getCourse());
            pst.setFloat(4, student.getPercentage());

            int res = pst.executeUpdate();

            if (res > 0)
                System.out.println("Student Inserted Successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // View All
    public void retrieve() {

        String qry = "SELECT * FROM student";

        try {

            pst = con.prepareStatement(qry);

            ResultSet rs = pst.executeQuery();

            System.out.println("-----------------------------------------------");
            System.out.println("Roll\tName\tCourse\tPercentage");
            System.out.println("-----------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("roll") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getString("course") + "\t" +
                        rs.getFloat("percentage"));

            }

            System.out.println("-----------------------------------------------");

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // Search
    public Student retrieve(int roll) {

        Student st = null;

        String qry = "SELECT * FROM student WHERE roll=?";

        try {

            pst = con.prepareStatement(qry);

            pst.setInt(1, roll);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                st = new Student(
                        rs.getInt("roll"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getFloat("percentage"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return st;

    }

    // Update
    public void updateStudent(int roll, Student student) {

        String qry = "UPDATE student SET name=?,course=?,percentage=? WHERE roll=?";

        try {

            pst = con.prepareStatement(qry);

            pst.setString(1, student.getName());
            pst.setString(2, student.getCourse());
            pst.setFloat(3, student.getPercentage());
            pst.setInt(4, roll);

            int res = pst.executeUpdate();

            if (res > 0)
                System.out.println("Student Updated Successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // Delete
    public void deleteStudent(int roll) {

        String qry = "DELETE FROM student WHERE roll=?";

        try {

            pst = con.prepareStatement(qry);

            pst.setInt(1, roll);

            int res = pst.executeUpdate();

            if (res > 0)
                System.out.println("Student Deleted Successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}

public class Test {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Student s1 = new Student(21, "Sharmil", "BE-CSE", 90);
        Student s2 = new Student(22, "Mohan", "BE", 100);
        // Insert
        dao.storeStudent(s1);
        dao.storeStudent(s2);

        // View
        dao.retrieve();

        // Search
        Student st = dao.retrieve(11);

        if (st != null) {

            System.out.println("\nStudent Found");
            System.out.println(st.getRoll() + " " +
                    st.getName() + " " +
                    st.getCourse() + " " +
                    st.getPercentage());

        }

        // Update
        Student updated = new Student(12, "Mohana Prasath", "BE-CSE", 95);

        dao.updateStudent(12, updated);

        dao.retrieve();

        // Delete
        dao.deleteStudent(12);

        dao.retrieve();

    }

}
package com.sms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.sms.model.Student;
import com.sms.util.DBConnection;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    private Connection con;

    // Constructor
    public StudentDAO() {
        con = DBConnection.getConnection();
    }
    
    

    // Add Student
    public boolean addStudent(Student student) {

        String sql = "INSERT INTO student(name, email, phone, course, address, date_of_birth) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setString(4, student.getCourse());
            ps.setString(5, student.getAddress());
            ps.setString(6, student.getDateOfBirth());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student added successfully.");
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    
    public List<Student> getAllStudents() {

        List<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM student";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student student = new Student();

                student.setStudentId(rs.getInt("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setCourse(rs.getString("course"));
                student.setAddress(rs.getString("address"));
                student.setDateOfBirth(rs.getString("date_of_birth"));

                list.add(student);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    
    public Student searchStudentById(int studentId) {

        Student student = null;

        String sql = "SELECT * FROM student WHERE student_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                student = new Student();

                student.setStudentId(rs.getInt("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setCourse(rs.getString("course"));
                student.setAddress(rs.getString("address"));
                student.setDateOfBirth(rs.getString("date_of_birth"));
            }

            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return student;
    }
    
    
    public boolean updateStudent(Student student) {

        String sql = "UPDATE student SET name=?, email=?, phone=?, course=?, address=?, date_of_birth=? WHERE student_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setString(4, student.getCourse());
            ps.setString(5, student.getAddress());
            ps.setString(6, student.getDateOfBirth());
            ps.setInt(7, student.getStudentId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public boolean deleteStudent(int studentId) {

        String sql = "DELETE FROM student WHERE student_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public List<Student> searchStudentByName(String name) {

        List<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM student WHERE name LIKE ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Student student = new Student();

                student.setStudentId(rs.getInt("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setCourse(rs.getString("course"));
                student.setAddress(rs.getString("address"));
                student.setDateOfBirth(rs.getString("date_of_birth"));

                list.add(student);
            }

            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public int getTotalStudents() {

        int count = 0;

        String sql = "SELECT COUNT(*) FROM student";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    
    public int getStudentCountByCourse(String course) {

        int count = 0;

        String sql = "SELECT COUNT(*) FROM student WHERE course=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, course);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    
    
    
}
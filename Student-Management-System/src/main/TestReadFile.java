package main;

import java.util.ArrayList;

import model.Student;
import util.FileUtility;

public class TestReadFile {

    public static void main(String[] args) {

        FileUtility fileUtility = new FileUtility();

        ArrayList<Student> students = fileUtility.loadStudents();

        if (students.isEmpty()) {
            System.out.println("No students found in the file.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
}
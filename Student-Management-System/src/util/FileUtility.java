package util;

import java.io.File;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import model.Student;

public class FileUtility {

    private static final String FILE_NAME = "students.dat";

    // Save Student List into File
    public void saveStudents(ArrayList<Student> studentList) {

        try {

            ObjectOutputStream output =
                    new ObjectOutputStream(
                            new FileOutputStream(FILE_NAME));

            output.writeObject(studentList);

            output.close();

            System.out.println("Student data saved successfully.");

        } catch (Exception e) {

            System.out.println("Error while saving file.");

            e.printStackTrace();

        }

    }

    // Load Student List from File
    @SuppressWarnings("unchecked")
    public ArrayList<Student> loadStudents() {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {

                return new ArrayList<>();

            }

            ObjectInputStream input =
                    new ObjectInputStream(
                            new FileInputStream(FILE_NAME));

            ArrayList<Student> studentList =
                    (ArrayList<Student>) input.readObject();

            input.close();

            return studentList;

        } catch (Exception e) {

            System.out.println("Error while loading file.");

            e.printStackTrace();

        }

        return new ArrayList<>();

    }
    
    public void exportStudents(ArrayList<Student> studentList) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter("students.txt"));

            for(Student student : studentList) {

                writer.write(
                        student.getId() + "," +
                        student.getName() + "," +
                        student.getAge() + "," +
                        student.getGender() + "," +
                        student.getEmail() + "," +
                        student.getPhone() + "," +
                        student.getCourse() + "," +
                        student.getAddress() + "," +
                        student.getPercentage());

                writer.newLine();

            }

            writer.close();

            System.out.println("students.txt created successfully.");

        } catch(IOException e) {

            e.printStackTrace();

        }

    }

}

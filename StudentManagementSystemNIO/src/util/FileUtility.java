package util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import model.Student;

public class FileUtility {

    private static final Path FILE_PATH = Paths.get("students.dat");
    private static final Path TEXT_PATH = Paths.get("students.txt");

    // Save Student List
    public void saveStudents(ArrayList<Student> studentList) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                        Files.newOutputStream(FILE_PATH))) {

            output.writeObject(studentList);

            System.out.println("Student data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error while saving file.");
            e.printStackTrace();

        }

    }

    // Load Student List
    @SuppressWarnings("unchecked")
    public ArrayList<Student> loadStudents() {

        try {

            if (!Files.exists(FILE_PATH)) {

                return new ArrayList<>();

            }

            ObjectInputStream input =
                    new ObjectInputStream(
                            Files.newInputStream(FILE_PATH));

            ArrayList<Student> studentList =
                    (ArrayList<Student>) input.readObject();

            input.close();

            return studentList;

        } catch (IOException | ClassNotFoundException e) {

            return new ArrayList<>();

        }

    }

    // Export Students to Text File
    public void exportStudents(ArrayList<Student> studentList) {

        try (BufferedWriter writer =
                Files.newBufferedWriter(TEXT_PATH)) {

            for (Student student : studentList) {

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

            System.out.println("students.txt created successfully.");

        } catch (IOException e) {

            System.out.println("Error while exporting text file.");
            e.printStackTrace();

        }

    }

}
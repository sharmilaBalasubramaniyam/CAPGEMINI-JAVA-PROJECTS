package main;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import exception.DuplicateStudentException;
import exception.StudentNotFoundException;
import model.Student;
import service.StudentService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("      STUDENT MANAGEMENT SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort Students");
            System.out.println("7. Exit");
            System.out.println("==========================================");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Please enter numbers only.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

            case 1:

                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Gender: ");
                String gender = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Phone: ");
                String phone = sc.nextLine();

                System.out.print("Enter Course: ");
                String course = sc.nextLine();

                System.out.print("Enter Address: ");
                String address = sc.nextLine();

                System.out.print("Enter Percentage: ");
                double percentage = sc.nextDouble();
                sc.nextLine();

                Student student = new Student(
                        id,
                        name,
                        age,
                        gender,
                        email,
                        phone,
                        course,
                        address,
                        percentage);

                try {
                    service.addStudent(student);
                } catch (DuplicateStudentException e) {
                    System.out.println(e.getMessage());
                }

                break;

            case 2:

                service.viewStudents();
                break;

            case 3:

                System.out.println("\nSearch Student");
                System.out.println("1. Search by ID");
                System.out.println("2. Search by Name");
                System.out.println("3. Search by Course");

                System.out.print("Enter Choice: ");
                int searchChoice = sc.nextInt();
                sc.nextLine();

                switch (searchChoice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();
                    sc.nextLine();

                    Student found = service.searchStudent(searchId);

                    if (found != null)
                        System.out.println(found);
                    else
                        System.out.println("Student not found.");

                    break;

                case 2:

                    System.out.print("Enter Student Name: ");
                    String searchName = sc.nextLine();

                    Student studentByName = service.searchStudentByName(searchName);

                    if (studentByName != null)
                        System.out.println(studentByName);
                    else
                        System.out.println("Student not found.");

                    break;

                case 3:

                    System.out.print("Enter Course: ");
                    String searchCourse = sc.nextLine();

                    ArrayList<Student> students =
                            service.searchStudentByCourse(searchCourse);

                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }

                    break;

                default:
                    System.out.println("Invalid Choice");
                }

                break;

            case 4:

                System.out.print("Enter Student ID: ");
                int updateId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Course: ");
                String newCourse = sc.nextLine();

                System.out.print("Enter New Phone: ");
                String newPhone = sc.nextLine();

                System.out.print("Enter New Address: ");
                String newAddress = sc.nextLine();

                System.out.print("Enter New Percentage: ");
                double newPercentage = sc.nextDouble();
                sc.nextLine();

                try {
                    service.updateStudent(updateId,
                            newCourse,
                            newPhone,
                            newAddress,
                            newPercentage);
                } catch (StudentNotFoundException e) {
                    System.out.println(e.getMessage());
                }

                break;

            case 5:

                System.out.print("Enter Student ID: ");
                int deleteId = sc.nextInt();
                sc.nextLine();

                try {
                    service.deleteStudent(deleteId);
                } catch (StudentNotFoundException e) {
                    System.out.println(e.getMessage());
                }

                break;

            case 6:

                System.out.println("\nSort Students");
                System.out.println("1. Sort by Name");
                System.out.println("2. Sort by Age");
                System.out.println("3. Sort by Percentage");
                System.out.println("4. Sort by Student ID");

                System.out.print("Enter Choice: ");
                int sortChoice = sc.nextInt();
                sc.nextLine();

                switch (sortChoice) {

                case 1:
                    service.sortByName();
                    break;

                case 2:
                    service.sortByAge();
                    break;

                case 3:
                    service.sortByPercentage();
                    break;

                case 4:
                    service.sortById();
                    break;

                default:
                    System.out.println("Invalid Choice");
                }

                service.viewStudents();

                break;

            case 7:

                System.out.println("Thank You!");
                sc.close();
                return;

            default:

                System.out.println("Invalid Choice");
            }

        }

    }

}
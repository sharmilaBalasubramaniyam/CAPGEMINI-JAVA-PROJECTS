package main;

import java.util.Scanner;

import exception.DuplicateStudentException;
import exception.StudentNotFoundException;
import model.Student;
import service.StudentService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Search Student by Course");
            System.out.println("6. Update Student");
            System.out.println("7. Delete Student");
            System.out.println("8. Sort by Name");
            System.out.println("9. Sort by Age");
            System.out.println("10. Sort by Percentage");
            System.out.println("11. Sort by Student ID");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:

                try {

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

                    Student student = new Student(id, name, age, gender,
                            email, phone, course, address, percentage);

                    studentService.addStudent(student);

                } catch (DuplicateStudentException e) {

                    System.out.println(e.getMessage());

                }

                break;

            case 2:

                studentService.viewStudents();

                break;

            case 3:

                System.out.print("Enter Student ID: ");
                int searchId = sc.nextInt();
                sc.nextLine();

                Student student = studentService.searchStudent(searchId);

                if (student != null) {

                    System.out.println(student);

                } else {

                    System.out.println("Student not found.");

                }

                break;

            case 4:

                System.out.print("Enter Student Name: ");
                String searchName = sc.nextLine();

                studentService.searchStudentByName(searchName);

                break;

            case 5:

                System.out.print("Enter Course: ");
                String searchCourse = sc.nextLine();

                studentService.searchStudentByCourse(searchCourse);

                break;

            case 6:

                try {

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

                    studentService.updateStudent(updateId, newCourse,
                            newPhone, newAddress, newPercentage);

                } catch (StudentNotFoundException e) {

                    System.out.println(e.getMessage());

                }

                break;

            case 7:

                try {

                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    studentService.deleteStudent(deleteId);

                } catch (StudentNotFoundException e) {

                    System.out.println(e.getMessage());

                }

                break;

            case 8:

                studentService.sortByName();

                break;

            case 9:

                studentService.sortByAge();

                break;

            case 10:

                studentService.sortByPercentage();

                break;

            case 11:

                studentService.sortById();

                break;

            case 0:

                System.out.println("Thank you for using Student Management System.");
                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while (choice != 0);

        sc.close();

    }

}
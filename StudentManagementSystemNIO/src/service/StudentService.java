package service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import exception.DuplicateStudentException;
import exception.StudentNotFoundException;
import model.Student;
import util.FileUtility;

public class StudentService {

    private ArrayList<Student> studentList;
    private FileUtility fileUtility;

    // Constructor
    public StudentService() {

        fileUtility = new FileUtility();
        studentList = fileUtility.loadStudents();

    }

    // Add Student
    public void addStudent(Student student)
            throws DuplicateStudentException {

        if (!isValidStudentId(student.getId()))
            return;

        if (!isValidName(student.getName()))
            return;

        if (!isValidAge(student.getAge()))
            return;

        if (!isValidGender(student.getGender()))
            return;

        if (!isValidEmail(student.getEmail()))
            return;

        if (emailExists(student.getEmail())) {

            System.out.println("Email already exists.");
            return;

        }

        if (!isValidPhone(student.getPhone()))
            return;

        if (!isValidCourse(student.getCourse()))
            return;

        if (!isValidAddress(student.getAddress()))
            return;

        if (!isValidPercentage(student.getPercentage()))
            return;

        if (isDuplicateId(student.getId())) {

            throw new DuplicateStudentException(
                    "Student ID already exists.");

        }

        studentList.add(student);

        fileUtility.saveStudents(studentList);
        fileUtility.exportStudents(studentList);

        System.out.println("Student added successfully.");

    }

    // View Students
    public void viewStudents() {

        if (studentList.isEmpty()) {

            System.out.println("No Students Found.");
            return;

        }

        for (Student student : studentList) {

            System.out.println(student);

        }

    }
    
    
 // Search Student by ID
    public Student searchStudent(int id) {

        for (Student student : studentList) {

            if (student.getId() == id) {

                return student;

            }

        }

        return null;

    }

    // Search Student by Name
    public Student searchStudentByName(String name) {

        for (Student student : studentList) {

            if (student.getName().equalsIgnoreCase(name)) {

                return student;

            }

        }

        return null;

    }

    // Search Student by Course
    public ArrayList<Student> searchStudentByCourse(String course) {

        ArrayList<Student> students = new ArrayList<>();

        for (Student student : studentList) {

            if (student.getCourse().equalsIgnoreCase(course)) {

                students.add(student);

            }

        }

        return students;

    }
    
 // Update Student
    public void updateStudent(int id,
                              String course,
                              String phone,
                              String address,
                              double percentage)
            throws StudentNotFoundException {

        Student student = searchStudent(id);

        if (student == null) {

            throw new StudentNotFoundException("Student not found.");

        }

        if (!isValidCourse(course))
            return;

        if (!isValidPhone(phone))
            return;

        if (!isValidAddress(address))
            return;

        if (!isValidPercentage(percentage))
            return;

        student.setCourse(course);
        student.setPhone(phone);
        student.setAddress(address);
        student.setPercentage(percentage);

        fileUtility.saveStudents(studentList);
        fileUtility.exportStudents(studentList);

        System.out.println("Student updated successfully.");

    }

    // Delete Student
    public void deleteStudent(int id)
            throws StudentNotFoundException {

        Student student = searchStudent(id);

        if (student == null) {

            throw new StudentNotFoundException("Student not found.");

        }

        studentList.remove(student);

        fileUtility.saveStudents(studentList);
        fileUtility.exportStudents(studentList);

        System.out.println("Student deleted successfully.");

    }
    
 // Sort by Name
    public void sortByName() {

        Collections.sort(studentList,
                Comparator.comparing(Student::getName));

        fileUtility.saveStudents(studentList);
        fileUtility.exportStudents(studentList);

        System.out.println("Students sorted by Name.");

    }

    // Sort by Age
    public void sortByAge() {

        Collections.sort(studentList,
                Comparator.comparingInt(Student::getAge));

        fileUtility.saveStudents(studentList);
        fileUtility.exportStudents(studentList);

        System.out.println("Students sorted by Age.");

    }

    // Sort by Percentage
    public void sortByPercentage() {

        Collections.sort(studentList,
                Comparator.comparingDouble(Student::getPercentage));

        fileUtility.saveStudents(studentList);
        fileUtility.exportStudents(studentList);

        System.out.println("Students sorted by Percentage.");

    }

    // Sort by Student ID
    public void sortById() {

        Collections.sort(studentList,
                Comparator.comparingInt(Student::getId));

        fileUtility.saveStudents(studentList);
        fileUtility.exportStudents(studentList);

        System.out.println("Students sorted by Student ID.");

    }
    
 // Get Student List
    public ArrayList<Student> getStudentList() {

        return studentList;

    }

    // Check Duplicate Email
    public boolean emailExists(String email) {

        for (Student student : studentList) {

            if (student.getEmail().equalsIgnoreCase(email)) {

                return true;

            }

        }

        return false;

    }

    // Validate Student ID
    private boolean isValidStudentId(int id) {

        if (id <= 0) {

            System.out.println("Student ID must be greater than 0.");
            return false;

        }

        return true;

    }

    // Validate Student Name
    private boolean isValidName(String name) {

        if (name == null || name.trim().isEmpty()) {

            System.out.println("Student name cannot be empty.");
            return false;

        }

        return true;

    }

    // Validate Age
    private boolean isValidAge(int age) {

        if (age < 17 || age > 60) {

            System.out.println("Age must be between 17 and 60.");
            return false;

        }

        return true;

    }

    // Validate Gender
    private boolean isValidGender(String gender) {

        if (gender == null || gender.trim().isEmpty()) {

            System.out.println("Gender cannot be empty.");
            return false;

        }

        if (!(gender.equalsIgnoreCase("Male")
                || gender.equalsIgnoreCase("Female")
                || gender.equalsIgnoreCase("Other"))) {

            System.out.println("Invalid Gender.");
            return false;

        }

        return true;

    }

    // Validate Email
    private boolean isValidEmail(String email) {

        if (email == null || email.trim().isEmpty()) {

            System.out.println("Email cannot be empty.");
            return false;

        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            System.out.println("Invalid Email.");
            return false;

        }

        return true;

    }

    // Validate Phone
    private boolean isValidPhone(String phone) {

        if (phone == null || phone.trim().isEmpty()) {

            System.out.println("Phone number cannot be empty.");
            return false;

        }

        if (phone.length() != 10) {

            System.out.println("Phone number must contain exactly 10 digits.");
            return false;

        }

        for (char ch : phone.toCharArray()) {

            if (!Character.isDigit(ch)) {

                System.out.println("Phone number must contain only digits.");
                return false;

            }

        }

        return true;

    }

    // Validate Course
    private boolean isValidCourse(String course) {

        if (course == null || course.trim().isEmpty()) {

            System.out.println("Course cannot be empty.");
            return false;

        }

        return true;

    }

    // Validate Address
    private boolean isValidAddress(String address) {

        if (address == null || address.trim().isEmpty()) {

            System.out.println("Address cannot be empty.");
            return false;

        }

        return true;

    }

    // Validate Percentage
    private boolean isValidPercentage(double percentage) {

        if (percentage < 0 || percentage > 100) {

            System.out.println("Percentage must be between 0 and 100.");
            return false;

        }

        return true;

    }

    // Check Duplicate Student ID
    private boolean isDuplicateId(int id) {

        return searchStudent(id) != null;

    }
    
    
    
}
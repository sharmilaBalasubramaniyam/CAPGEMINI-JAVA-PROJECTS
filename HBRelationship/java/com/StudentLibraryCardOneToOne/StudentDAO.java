package com.StudentLibraryCardOneToOne;

import java.util.Date;

import org.hibernate.Session;

public class StudentDAO {

    // Save Student and Library Card
	public void save() {

	    Session ses = HBUtil.getSesFac().openSession();
	    ses.beginTransaction();

	    LibraryCard card = new LibraryCard(new Date(), new Date());

	    Student student = new Student(
	            "Sharmila",
	            "sharmila@gmail.com",
	            new Date());

	    student.setLibraryCard(card);
	    card.setStudent(student);   // Add this line

	    ses.persist(student);

	    ses.getTransaction().commit();
	    ses.close();

	    System.out.println("Student and Library Card Saved Successfully.");
	}

    // Retrieve Student by ID
    public void retrieve() {

        Session ses = HBUtil.getSesFac().openSession();
        ses.beginTransaction();

        Student student = ses.get(Student.class, 1);

        if (student != null) {

            System.out.println("Student ID : " + student.getStudentId());
            System.out.println("Name       : " + student.getName());
            System.out.println("Email      : " + student.getEmail());
            System.out.println("DOB        : " + student.getDob());

            LibraryCard card = student.getLibraryCard();

            System.out.println("Card ID    : " + card.getCardId());
            System.out.println("Issue Date : " + card.getIssueDate());
            System.out.println("Expiry Date: " + card.getExpiryDate());

        } else {
            System.out.println("Student Not Found.");
        }

        ses.getTransaction().commit();
        ses.close();
    }

    // Update Expiry Date
    public void updateExpiryDate() {

        Session ses = HBUtil.getSesFac().openSession();
        ses.beginTransaction();

        Student student = ses.get(Student.class, 1);

        if (student != null) {

            LibraryCard card = student.getLibraryCard();

            card.setExpiryDate(new Date());

            System.out.println("Expiry Date Updated Successfully.");
        }

        ses.getTransaction().commit();
        ses.close();
    }

    // Delete Student
    public void delete() {

        Session ses = HBUtil.getSesFac().openSession();
        ses.beginTransaction();

        Student student = ses.get(Student.class, 1);

        if (student != null) {

            ses.remove(student);

            System.out.println("Student Deleted Successfully.");
        } else {
            System.out.println("Student Not Found.");
        }

        ses.getTransaction().commit();
        ses.close();
    }
}
package com.StudentLibraryCardOneToOne;

import java.util.Date;
import jakarta.persistence.*;

@Entity
@Table(name = "library_card")
public class LibraryCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cardId;


    private Date issueDate;


    private Date expiryDate;

    @OneToOne(mappedBy = "libraryCard")
    private Student student;

    public LibraryCard() {
    }

    public LibraryCard(Date issueDate, Date expiryDate) {
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
    }

    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
package com.kce.bean;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "ISSUE_TBL")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ISSUE_ID")
    private int issueId;

    @Column(name = "BOOK_ID")
    private String bookId;

    @Column(name = "STUDENT_ID")
    private String studentId;

    @Column(name = "STUDENT_NAME")
    private String studentName;

    @Temporal(TemporalType.DATE)
    @Column(name = "ISSUE_DATE")
    private Date issueDate;

    public Issue() {}

	public void setReturnDate(Date date) {
		// TODO Auto-generated method stub
		
	}

	public void setStudentName(String studentName2) {
		// TODO Auto-generated method stub
		
	}

	public void setIssueDate(Date date) {
		// TODO Auto-generated method stub
		
	}

	public void setStudentID(String studentID2) {
		// TODO Auto-generated method stub
		
	}

	public void setBookID(String bookID2) {
		// TODO Auto-generated method stub
		
	}

    // Getters and Setters
}
package com.kce.bean;

import jakarta.persistence.*;

@Entity
@Table(name = "BOOK_TBL")
public class Book {

    @Id
    @Column(name = "BOOK_ID")
    private String bookId;

    @Column(name = "TITLE")
    private String title;

    @Column(name = "AUTHOR")
    private String author;

    @Column(name = "TOTAL_COPIES")
    private int totalCopies;

    @Column(name = "AVAILABLE_COPIES")
    private int availableCopies;

    public Book() {}

	public void setAvailableCopies(int newCopies) {
		// TODO Auto-generated method stub
		
	}

	public int getAvailableCopies() {
		// TODO Auto-generated method stub
		return 0;
	}

    // Getters and Setters
}
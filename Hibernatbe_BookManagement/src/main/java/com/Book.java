package com;

import javax.persistence.*;

@Entity
@Table(name = "book_system1")

public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   
    @Column(name = "Book_Id")
    private int BookId;

    @Column(name = "Book_Title", nullable = false)
    private String title;

    @Column(name = "Book_Author", nullable = false)
    private String author;

    @Column(name = "Book_Price", nullable = false)
    private double price;

    public Book() {}

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public int getBookId() {
        return BookId;
    }

    public void setBookId(int bookId) {
        BookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
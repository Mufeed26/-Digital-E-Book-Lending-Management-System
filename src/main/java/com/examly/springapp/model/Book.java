package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="book")
public class Book {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int bookId;
    private String title;
    private String author;
    private boolean available;
    
    @ManyToOne
    @JoinColumn(name = "category_id")
    private BookCategory bookCategory;
    
    public Book() {
    }
    
    public Book(int bookId, String title, String author, boolean available, BookCategory bookCategory) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = available;
        this.bookCategory = bookCategory;
    }
    
    public int getBookId() {
        return bookId;
    }
    
    public void setBookId(int bookId) {
        this.bookId = bookId;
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
    
    public boolean isAvailable() {
        return available;
    }
    
    public void setAvailable(boolean available) {
        this.available = available;
    }
    
    public BookCategory getBookCategory() {
        return bookCategory;
    }
    
    public void setBookCategory(BookCategory bookCategory) {
        this.bookCategory = bookCategory;
    }
}

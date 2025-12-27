package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService {
    
    @Autowired
    private BookRepo bookRepo;
    
    @Override
    public Book saveBook(Book book) {
        return bookRepo.save(book);
    }
    
    @Override
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }
    
    @Override
    public Book getBookById(Integer id) {
        return bookRepo.findById(id).orElse(null);
    }
    
    @Override
    public Book updateBook(Integer id, Book book) {
        book.setBookId(id);
        return bookRepo.save(book);
    }
    
    @Override
    public void deleteBook(Integer id) {
        bookRepo.deleteById(id);
    }
    
    @Override
    public List<Book> getBooksByCategoryName(String categoryName) {
        return bookRepo.findByBookCategoryCategoryName(categoryName);
    }
    
    @Override
    public List<Book> getBooksByTitle(String title) {
        return bookRepo.findByTitle(title);
    }
}
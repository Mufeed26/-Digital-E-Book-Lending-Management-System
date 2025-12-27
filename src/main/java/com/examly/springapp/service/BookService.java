package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Book;

public interface BookService {
    Book saveBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(Integer id);
    Book updateBook(Integer id, Book book);
    void deleteBook(Integer id);
    List<Book> getBooksByCategoryName(String categoryName);
    List<Book> getBooksByTitle(String title);
}

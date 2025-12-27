package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Book;

@Repository
public interface BookRepo extends JpaRepository<Book, Integer> {
    
    @Query("SELECT b FROM Book b WHERE b.bookCategory.categoryName = :categoryName")
    List<Book> findByBookCategoryCategoryName(@Param("categoryName") String categoryName);
    
    List<Book> findByTitle(String title);
}

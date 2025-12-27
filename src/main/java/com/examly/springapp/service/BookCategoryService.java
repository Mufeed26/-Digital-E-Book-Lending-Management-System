package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.BookCategory;

public interface BookCategoryService {
    BookCategory saveCategory(BookCategory category);
    List<BookCategory> getAllCategories();
    BookCategory getCategoryById(Long id);
    BookCategory updateCategory(Long id, BookCategory category);
    void deleteCategory(Long id);
    Page<BookCategory> getCategoriesWithPagination(Pageable pageable);
}

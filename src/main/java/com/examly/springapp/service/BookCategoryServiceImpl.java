package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {
    
    @Autowired
    private BookCategoryRepo categoryRepo;
    
    @Override
    public BookCategory saveCategory(BookCategory category) {
        return categoryRepo.save(category);
    }
    
    @Override
    public List<BookCategory> getAllCategories() {
        return categoryRepo.findAll();
    }
    
    @Override
    public BookCategory getCategoryById(Long id) {
        return categoryRepo.findById(id).orElse(null);
    }
    
    @Override
    public BookCategory updateCategory(Long id, BookCategory category) {
        category.setCategoryId(id);
        return categoryRepo.save(category);
    }
    
    @Override
    public void deleteCategory(Long id) {
        categoryRepo.deleteById(id);
    }
    
    @Override
    public Page<BookCategory> getCategoriesWithPagination(Pageable pageable) {
        return categoryRepo.findAll(pageable);
    }
}

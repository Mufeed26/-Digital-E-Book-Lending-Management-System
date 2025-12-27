package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController { 

    @Autowired
    private BookCategoryRepo categoryRepo;

    @PostMapping
    public ResponseEntity<BookCategory> createCategory(@RequestBody(required = false) BookCategory category){
        if (category == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(categoryRepo.save(category), HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<BookCategory>> getAllCategories() {
    List<BookCategory> categories = categoryRepo.findAll();
    if (categories.isEmpty()) {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
        return new ResponseEntity<>(categories,HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        return categoryRepo.findById(id)
              .<ResponseEntity<?>>map(category -> ResponseEntity.ok(category))
              .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book category not found"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> updateCategory(@PathVariable Long id,@RequestBody BookCategory category) {
        category.setCategoryId(id);
        return new ResponseEntity<>(categoryRepo.save(category),HttpStatus.OK);
    }

   @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
    categoryRepo.deleteById(id);
    return new ResponseEntity<>(HttpStatus.OK);
    }
    
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> getCategoriesWithPagination(@PathVariable int page, @PathVariable int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BookCategory> categories = categoryRepo.findAll(pageable);
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }


}

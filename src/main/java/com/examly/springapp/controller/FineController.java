package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;

@RestController
@RequestMapping("/api/fines")
public class FineController {
    
    @Autowired
    private FineRepo fineRepo;
    
    @PostMapping
    public ResponseEntity<Fine> createFine(@RequestBody Fine fine) {
        return new ResponseEntity<>(fineRepo.save(fine), HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Fine>> getAllFines() {
        List<Fine> fines = fineRepo.findAll();
        return new ResponseEntity<>(fines, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFineById(@PathVariable Long id) {
        return fineRepo.findById(id)
                .map(fine -> ResponseEntity.ok(fine))
                .orElse(ResponseEntity.notFound().build());
    }
}

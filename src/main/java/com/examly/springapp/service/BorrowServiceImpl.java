package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;

@Service
public class BorrowServiceImpl implements BorrowService {
    
    @Autowired
    private BorrowRepo borrowRepo;
    
    @Override
    public Borrow saveBorrow(Borrow borrow) {
        return borrowRepo.save(borrow);
    }
    
    @Override
    public List<Borrow> getAllBorrows() {
        return borrowRepo.findAll();
    }
    
    @Override
    public Borrow getBorrowById(Long id) {
        return borrowRepo.findById(id).orElse(null);
    }
    
    @Override
    public Borrow updateBorrow(Long id, Borrow borrow) {
        borrow.setBorrowId(id);
        return borrowRepo.save(borrow);
    }
    
    @Override
    public void deleteBorrow(Long id) {
        borrowRepo.deleteById(id);
    }
}

package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Borrow;

public interface BorrowService {
    Borrow saveBorrow(Borrow borrow);
    List<Borrow> getAllBorrows();
    Borrow getBorrowById(Long id);
    Borrow updateBorrow(Long id, Borrow borrow);
    void deleteBorrow(Long id);
}

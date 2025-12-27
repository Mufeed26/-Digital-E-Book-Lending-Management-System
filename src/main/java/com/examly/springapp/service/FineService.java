package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Fine;

public interface FineService {
    Fine saveFine(Fine fine);
    List<Fine> getAllFines();
    Fine getFineById(Long id);
    Fine updateFine(Long id, Fine fine);
    void deleteFine(Long id);
}

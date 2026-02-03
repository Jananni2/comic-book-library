package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;

@Service
public class BorrowService {
    @Autowired
    private BorrowRepo borrowRepo;
    public Borrow addBorrow(Borrow borrow){
        return borrowRepo.save(borrow);
    }
    public List<Borrow> getAllBorrows(){
        return borrowRepo.findAll();
    }
}

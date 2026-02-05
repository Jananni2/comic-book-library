package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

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
    public Optional<Borrow> getBorrowsById(Long Id){
      return borrowRepo.findById(Id); 
    }
       public Borrow updateBorrow(Long borrowId, Borrow borrow) {

        Borrow existing = borrowRepo.findById(borrowId)
                .orElseThrow(() -> new RuntimeException("Borrow not found"));
 
        existing.setBorrowDate(borrow.getBorrowDate());
        existing.setReturnDate(borrow.getReturnDate());
        existing.setBook(borrow.getBook());
        existing.setMember(borrow.getMember());

        return borrowRepo.save(existing);
    }

    
    public void deleteBorrow(Long borrowId) {

        if (!borrowRepo.existsById(borrowId)) {
            throw new RuntimeException("Borrow not found");
        }

        borrowRepo.deleteById(borrowId);
    }
}

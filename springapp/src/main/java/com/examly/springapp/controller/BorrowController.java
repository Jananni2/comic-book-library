package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.examly.springapp.model.*;
import com.examly.springapp.model.Borrow;
import com.examly.springapp.service.BorrowService;
@RestController
@RequestMapping("/api/borrows")
public class BorrowController {
   @Autowired
   private BorrowService borrowService;
   @PostMapping
   public ResponseEntity<?> addBorrow(@RequestBody Borrow borrow){
      Borrow saved = borrowService.addBorrow(borrow);
      return new ResponseEntity<>(saved,HttpStatus.CREATED);
   }

   @GetMapping
   public ResponseEntity<?> getAllBorrows(){
      List<Borrow> list = borrowService.getAllBorrows();
      return new ResponseEntity<>(list,HttpStatus.OK);
   }
   
   @GetMapping("/{borrowId}")
   public  ResponseEntity<?> getBorrowsById(@PathVariable Long borrowId){
      Optional<Borrow> borrow = borrowService.getBorrowsById(borrowId);
      return new ResponseEntity<>(borrow,HttpStatus.OK);
   }
    @PutMapping("/{borrowId}")
public ResponseEntity<?> updateBorrow(@PathVariable Long borrowId,
                                      @RequestBody Borrow borrow) {

    Borrow updated = borrowService.updateBorrow(borrowId, borrow);
    return new ResponseEntity<>(updated, HttpStatus.OK);
}

@DeleteMapping("/{borrowId}")
public ResponseEntity<?> deleteBorrow(@PathVariable Long borrowId) {

    borrowService.deleteBorrow(borrowId);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
}


   }  


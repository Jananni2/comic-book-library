package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/borrow")
public class BorrowController {
   @GetMapping("/{borrowId}")
   public String getBookById(@PathVariable int borrowId){
    return "Book id is " + borrowId ;
   }  
}

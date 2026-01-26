package com.examly.springapp.controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.model.BookCategory;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {
    @PostMapping
    public ResponseEntity<BookCategory> createCategory(
      @RequestBody @Validated BookCategory bookCategory 
    ){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookCategory);
    }
    @GetMapping
    public ResponseEntity<List<BookCategory>>getAllCategories(){
      List<BookCategory> categories = new ArrayList<>();

      if(categories.isEmpty()){
        return ResponseEntity.noContent().build();
      }
      return ResponseEntity.ok(categories);
    }
    @GetMapping("/{id}")
    public ResponseEntity<String> getcategoryById(@PathVariable int id){
      return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book category not found");
    } 
    @PutMapping("/{id}")
    public ResponseEntity<String> updatecategory(@PathVariable int id) {
      return ResponseEntity.ok("Updated");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable int id){
      return ResponseEntity.ok("Deleted");
    }
}

   
    


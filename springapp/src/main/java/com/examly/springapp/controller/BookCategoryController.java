package com.examly.springapp.controller;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

  @Autowired
  private BookCategoryService bookCategoryService;

    @PostMapping
    public ResponseEntity<BookCategory> createCategory( @RequestBody @Validated BookCategory bookCategory )
    {
      BookCategory saved = bookCategoryService.addBookCategory(bookCategory);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<BookCategory>>getAllCategories(){
      List<BookCategory> categories = bookCategoryService.getAllBookCategories();
      if(categories.isEmpty()){
        return ResponseEntity.noContent().build();
      }
      return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id){
        Optional<BookCategory> category = bookCategoryService.getBookCategoryById(id);
        if(category.isEmpty()){
          return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book category not found");
        }
        return ResponseEntity.ok(category.get());
    } 

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> updatecategory(@PathVariable Long id,@RequestBody BookCategory bookCategory ) 
    {
       BookCategory updated = bookCategoryService.updateBookCategory(id,bookCategory);
       return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
     bookCategoryService.deleteBookCategory(id);
     return ResponseEntity.noContent().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> pageNumberApplied(@PathVariable int page,@PathVariable int size){
      Page<BookCategory> bookCategoryPages = bookCategoryService.getBookCategoryWithPagination(page,size);
      return new ResponseEntity<>(bookCategoryPages,HttpStatus.OK);
    }

    


}

   
    


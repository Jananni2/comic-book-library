package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Book;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.model.Member;
import com.examly.springapp.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    private BookService bookService;
    
    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody Book book){
        Book saved = bookService.addBook(book);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?>  getBooks(){
        List<Book> list = bookService.getAllBooks();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }
    
    
      @GetMapping("/{id}")
      public ResponseEntity<?> getBookById(@PathVariable Long id){
          Optional<Book> book = bookService.getBookById(id);
          if(!book.isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
          }
          return new ResponseEntity<>(book.get(),HttpStatus.OK);
     } 
       
     @GetMapping("/category/{bookCategory}")
     public ResponseEntity<?> getBooksByCategoryName(@PathVariable String bookCategory){
        List<Book> Books = bookService.getBooksByCategoryName(bookCategory);
        return new ResponseEntity<>(Books,HttpStatus.OK);
     }
     
     @PutMapping("/{id}")
     public ResponseEntity<?> updateBook(@PathVariable Long id,@RequestBody Book book){
         Book list = bookService.updateBook(id,book);
     return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<?> getBookByTitle(@PathVariable String title){
        String msg = "No book found with title: " + title;
        List<Book> list = bookService.findBookByTitle(title) ;
        if(list.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(msg);
        }
        return ResponseEntity.ok(list);
    }

}

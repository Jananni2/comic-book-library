package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Book;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookService {
   @Autowired
   private BookRepo bookRepo;
   
   public Book addBook(Book book){
    return bookRepo.save(book);
   }

   public List<Book> getAllBooks(){
    return bookRepo.findAll();
   }

     public Optional<Book> getBookById(Long id){
      return bookRepo.findById(id);
     }

       public List<Book> getBooksByCategoryName(String categoryName){
        return bookRepo.findByBookCategoryCategoryName(categoryName);
       }

    public Book updateBook(Long id,Book book){
  book.setBookId(id);
      return bookRepo.save(book);
   }

   public List<Book> findBookByTitle(String title){
    return bookRepo.findBookByTitle(title);
   }
}

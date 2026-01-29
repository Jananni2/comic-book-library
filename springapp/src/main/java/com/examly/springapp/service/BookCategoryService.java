package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryService  {
    @Autowired
    private BookCategoryRepo bookCategoryRepo;

    public BookCategory addBookCategory(BookCategory bookCategory){
        return bookCategoryRepo.save(bookCategory);
    }

    public List<BookCategory> getAllBookCategories(){
        return bookCategoryRepo.findAll();
    }

    public Optional<BookCategory> getBookCategoryById( Long categoryId ){
        return bookCategoryRepo.findById(categoryId);
    }

    public BookCategory updateBookCategory(Long categoryId,BookCategory bookCategory){
        bookCategory.setCategoryId(categoryId);
        return bookCategoryRepo.save(bookCategory);
    }

    public void deleteBookCategory(Long id){
        bookCategoryRepo.deleteById(id);
    }

    public Page<BookCategory> getBookCategoryWithPagination(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return bookCategoryRepo.findAll(pageable);
    }

}

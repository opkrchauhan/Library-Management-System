package com.op.librarymanagementsystem.controllers;

import com.op.librarymanagementsystem.dto.BookDTO;
import com.op.librarymanagementsystem.entities.Book;
import com.op.librarymanagementsystem.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;


    @GetMapping("/getallook")
    public ResponseEntity<List<Book>>getAllBook(){
        return ResponseEntity.ok(bookService.getAllBook());
    }

    @GetMapping("/getbooknyid/{id}")
    public ResponseEntity<Book>getBookById(@PathVariable("id") Long id){
        return ResponseEntity.ok(bookService.getBookById(id));
    }
    @PostMapping("/addbook")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Book>addBook(@RequestBody BookDTO bookDTO){
        return ResponseEntity.ok(bookService.addBook(bookDTO));
    }
    @PatchMapping("/updatebook/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Book>updateBook(@PathVariable("id") Long id, @RequestBody BookDTO bookDTO){
        return ResponseEntity.ok(bookService.updateBook(bookDTO));
    }

    @DeleteMapping("/deletebookbyid/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?>deleteBookById(@PathVariable("id") Long id){
        return ResponseEntity.ok(bookService.deleteBookById(id));
    }

}

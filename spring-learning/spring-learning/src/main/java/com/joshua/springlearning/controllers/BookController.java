package com.joshua.springlearning.controllers;

import java.util.List;
import com.joshua.springlearning.services.BookService;
import com.joshua.springlearning.models.Book;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class BookController {

  private final BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }
  
  @GetMapping("/books")
  public List<Book> getAllBooks() {
    return this.bookService.getAllBooks();
  }
  
}

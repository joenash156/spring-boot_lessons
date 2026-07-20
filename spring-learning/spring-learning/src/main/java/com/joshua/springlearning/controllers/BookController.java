package com.joshua.springlearning.controllers;

import java.util.List;
import com.joshua.springlearning.services.BookService;
import com.joshua.springlearning.models.Book;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class BookController {

  private final BookService bookService;

  public BookController(BookService bookService) {
    this.bookService = bookService;
  }
  
  // get all books
  @GetMapping("/books")
  public List<Book> getAllBooks() {
    return bookService.getAllBooks();
  }

  // add a book
  @PostMapping("/books")
  public Book addBook(@RequestBody Book book) {
    return bookService.addBook(book);
  }

  // get book by id
  @GetMapping("/books/{id}")
  public Book getBookById(@PathVariable Long id) {
    return bookService.getBookById(id);
  }

}

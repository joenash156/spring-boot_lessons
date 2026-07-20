package com.joshua.springlearning.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import com.joshua.springlearning.models.Book;

@Service
public class BookService {
  private final List<Book> books = new ArrayList<>();

  public BookService() {
    this.books.add(new Book(1L, "Pride and Prejudice", "Jane Austen"));
    this.books.add(new Book(2L, "To Kill a Mockingbird", "Harper Lee"));
  }

  // get all books
  public List<Book> getAllBooks() {
    return this.books;
  }
}

package com.joshua.springlearning.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import com.joshua.springlearning.models.Book;
import com.joshua.springlearning.exceptions.BookNotFoundException;

@Service
public class BookService {
  private final List<Book> books = new ArrayList<>();

  public BookService() {
    books.add(new Book(1L, "Pride and Prejudice", "Jane Austen"));
    books.add(new Book(2L, "To Kill a Mockingbird", "Harper Lee"));
  }

  // get all books
  public List<Book> getAllBooks() {
    return books;
  }

  // create/add a book and return it
  public Book addBook(Book book) {
    books.add(book);
    return book;
  }

  // get a book by id
  public Book getBookById(Long id) {
    for(Book book : books) {
      if (book.getId().equals(id)) {
        return book;
      }
    }

    throw new BookNotFoundException("Book with ID " + id + " was not found!");
  }
}

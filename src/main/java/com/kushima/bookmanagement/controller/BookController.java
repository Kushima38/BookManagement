package com.kushima.bookmanagement.controller;

import com.kushima.bookmanagement.data.Author;
import com.kushima.bookmanagement.data.BookSeries;
import com.kushima.bookmanagement.service.BookService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {
  private BookService service;

  @Autowired
  public BookController(BookService service){
    this.service = service;
  }

  @GetMapping("/bookList")
  public List<BookSeries> getBookSeriesList(){
    return service.getBookSeries();
  }

  @GetMapping("/authorList")
  public List<Author> getAuthorList(){
    return service.getAuthor();
  }
}

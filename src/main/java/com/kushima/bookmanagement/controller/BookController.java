package com.kushima.bookmanagement.controller;

import com.kushima.bookmanagement.converter.BookResponseConverter;
import com.kushima.bookmanagement.data.Author;
import com.kushima.bookmanagement.data.BookResponse;
import com.kushima.bookmanagement.data.BookSeries;
import com.kushima.bookmanagement.service.BookService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {
  private BookService service;
  private BookResponseConverter converter;

  @Autowired
  public BookController(BookService service,BookResponseConverter converter){
    this.service = service;
    this.converter = converter;
  }

  @GetMapping("/bookList")
  public List<BookSeries> getBookSeries(){

    return service.getAllBookSeries();
  }

  @GetMapping("/authorList")
  public List<Author> getAuthors(){
    return service.getAllAuthors();
  }

  @GetMapping("/BookResponses")
  public List<BookResponse> getBookResponses(){
    return converter.convertToBookResponses(service.getAllAuthors(),service.getAllBookSeries());
  }
}

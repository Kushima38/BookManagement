package com.kushima.bookmanagement.service;

import com.kushima.bookmanagement.data.Author;
import com.kushima.bookmanagement.data.BookSeries;
import com.kushima.bookmanagement.repository.BookRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class BookService {
  private BookRepository repository;

  @Autowired
  public BookService(BookRepository repository){
    this.repository = repository;
  }

  public List<Author> getAllAuthors(){
    return repository.findAllAuthors();
  }
  public List<BookSeries> getAllBookSeries(){
    return repository.findAllBookSeries();
  }
}

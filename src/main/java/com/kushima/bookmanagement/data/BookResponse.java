package com.kushima.bookmanagement.data;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookResponse {
  private Author author;
  private List<BookSeries> bookSeries;
}

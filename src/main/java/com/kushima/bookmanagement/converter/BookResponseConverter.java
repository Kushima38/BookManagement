package com.kushima.bookmanagement.converter;

import com.kushima.bookmanagement.data.Author;
import com.kushima.bookmanagement.data.BookResponse;
import com.kushima.bookmanagement.data.BookSeries;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class BookResponseConverter {
  public List<BookResponse> convertToBookResponses(List<Author> authors, List<BookSeries> bookSeriesList){
    /**
     * AuthorとBookSeriesを結合させたBookResponseの作成
     * AuthorとBookSeriesは1対多の関係のためBookSeriesはList
     */
    List<BookResponse> bookResponses =new ArrayList<>();
    for(Author author:authors){
      BookResponse bookResponse = new BookResponse();
      bookResponse.setAuthor(author);
      List<BookSeries> matchedBookSeriesList = new ArrayList<>();
      for (BookSeries bookSeries:bookSeriesList){
        if (author.getId().equals(bookSeries.getAuthorId())){
          matchedBookSeriesList.add(bookSeries);
        }
      }
      bookResponse.setBookSeries(matchedBookSeriesList);
      bookResponses.add(bookResponse);
    }
    return bookResponses;
  }
}

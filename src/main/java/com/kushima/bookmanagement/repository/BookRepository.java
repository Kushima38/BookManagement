package com.kushima.bookmanagement.repository;

import com.kushima.bookmanagement.data.Author;
import com.kushima.bookmanagement.data.BookSeries;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 本の情報を扱うリポジトリ
 * 全件検索、単一条件検索、作者情報の検索を行えるクラス
 */

@Mapper
public interface BookRepository {
  @Select("SELECT * FROM authors")
  List<Author> findAllAuthors();

  @Select("SELECT * FROM book_series")
  List<BookSeries> findAllBookSeries();
}

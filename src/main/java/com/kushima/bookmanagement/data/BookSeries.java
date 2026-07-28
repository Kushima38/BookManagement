package com.kushima.bookmanagement.data;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookSeries {
  private String id;
  private String authorId;
  private String title;
  private boolean seriesCompleted;
  private LocalDate registeredDate;
  private String remark;
  private boolean isDeleted;
}

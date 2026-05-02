package com.library.app.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class BookAuthorView {
    private Long bookId;
    private String bookTitle;
    private String genre;
    private int publicationYear;
    private Long authorId;
    private String authorName;
    private String authorNationality;
}

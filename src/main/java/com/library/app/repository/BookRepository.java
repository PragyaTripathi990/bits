package com.library.app.repository;

import com.library.app.entity.Book;
import com.library.app.dto.BookAuthorView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthorId(Long authorId);

    List<Book> findByGenreIgnoreCase(String genre);

    /* Custom JPQL inner join — returns book title, genre, year, and author name */
    @Query("SELECT new com.library.app.dto.BookAuthorView(" +
           "b.id, b.title, b.genre, b.publicationYear, a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a ORDER BY b.title")
    List<BookAuthorView> findAllBooksWithAuthor();
}

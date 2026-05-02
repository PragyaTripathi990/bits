package com.library.app.repository;

import com.library.app.dto.BookAuthorView;
import com.library.app.entity.Author;
import com.library.app.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired private BookRepository bookRepository;
    @Autowired private AuthorRepository authorRepository;

    private Author author;

    @BeforeEach
    void setUp() {
        author = authorRepository.save(
            Author.builder().name("Test Author").nationality("Indian").birthYear(1980).build());
        bookRepository.save(
            Book.builder().title("Test Book").genre("Fiction").publicationYear(2020).author(author).build());
    }

    @Test
    void findAllBooksWithAuthor_returnsJoinedResults() {
        List<BookAuthorView> results = bookRepository.findAllBooksWithAuthor();

        assertThat(results).isNotEmpty();
        assertThat(results.get(0).getAuthorName()).isEqualTo("Test Author");
        assertThat(results.get(0).getBookTitle()).isEqualTo("Test Book");
    }

    @Test
    void findByAuthorId_returnsOnlyBooksOfThatAuthor() {
        List<Book> books = bookRepository.findByAuthorId(author.getId());

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Test Book");
    }

    @Test
    void findByGenreIgnoreCase_isCaseInsensitive() {
        List<Book> books = bookRepository.findByGenreIgnoreCase("FICTION");

        assertThat(books).hasSize(1);
    }
}

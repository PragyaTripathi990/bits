package com.library.app.service;

import com.library.app.entity.Author;
import com.library.app.entity.Book;
import com.library.app.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock private BookRepository bookRepository;
    @Mock private AuthorService  authorService;
    @InjectMocks private BookService bookService;

    @Test
    void save_assignsAuthorAndPersists() {
        Author author = Author.builder().id(1L).name("Orwell").nationality("British").build();
        Book book = Book.builder().title("1984").genre("Dystopian").publicationYear(1949).build();

        when(authorService.findById(1L)).thenReturn(author);
        when(bookRepository.save(book)).thenReturn(book);

        Book result = bookService.save(book, 1L);

        assertThat(result.getAuthor()).isEqualTo(author);
        verify(bookRepository).save(book);
    }

    @Test
    void findById_throwsWhenNotFound() {
        when(bookRepository.findById(50L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.findById(50L))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("50");
    }

    @Test
    void update_changesAllFieldsAndAuthor() {
        Author oldAuthor = Author.builder().id(1L).name("Old").nationality("X").build();
        Author newAuthor = Author.builder().id(2L).name("New").nationality("Y").build();
        Book existing = Book.builder().id(1L).title("Old Title").genre("Old Genre")
                            .publicationYear(2000).author(oldAuthor).build();
        Book updated  = Book.builder().title("New Title").genre("New Genre").publicationYear(2023).build();

        when(bookRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(authorService.findById(2L)).thenReturn(newAuthor);
        when(bookRepository.save(existing)).thenReturn(existing);

        Book result = bookService.update(1L, updated, 2L);

        assertThat(result.getTitle()).isEqualTo("New Title");
        assertThat(result.getGenre()).isEqualTo("New Genre");
        assertThat(result.getPublicationYear()).isEqualTo(2023);
        assertThat(result.getAuthor().getName()).isEqualTo("New");
    }
}

package com.library.app.service;

import com.library.app.dto.BookAuthorView;
import com.library.app.entity.Author;
import com.library.app.entity.Book;
import com.library.app.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<BookAuthorView> findAllWithAuthor() {
        return bookRepository.findAllBooksWithAuthor();
    }

    public Book save(Book book, Long authorId) {
        Author author = authorService.findById(authorId);
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    public Book update(Long id, Book updated, Long authorId) {
        Book existing = findById(id);
        Author author = authorService.findById(authorId);
        existing.setTitle(updated.getTitle());
        existing.setGenre(updated.getGenre());
        existing.setPublicationYear(updated.getPublicationYear());
        existing.setAuthor(author);
        return bookRepository.save(existing);
    }
}

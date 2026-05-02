package com.library.app;

import com.library.app.entity.Author;
import com.library.app.entity.Book;
import com.library.app.repository.AuthorRepository;
import com.library.app.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) return;

        Author orwell    = save("George Orwell",       "British",    1903);
        Author tolkien   = save("J.R.R. Tolkien",      "British",    1892);
        Author rowling   = save("J.K. Rowling",        "British",    1965);
        Author kafka     = save("Franz Kafka",         "Czech",      1883);
        Author austen    = save("Jane Austen",         "British",    1775);
        Author marquez   = save("Gabriel García Márquez", "Colombian", 1927);
        Author hemingway = save("Ernest Hemingway",    "American",   1899);
        Author dostoevsky= save("Fyodor Dostoevsky",   "Russian",    1821);
        Author camus     = save("Albert Camus",        "French",     1913);
        Author twain     = save("Mark Twain",          "American",   1835);

        bookRepository.saveAll(List.of(
            book("Nineteen Eighty-Four",           "Dystopian Fiction", 1949, orwell),
            book("Animal Farm",                    "Political Satire",  1945, orwell),
            book("The Hobbit",                     "Fantasy",           1937, tolkien),
            book("The Lord of the Rings",          "Fantasy",           1954, tolkien),
            book("Harry Potter and the Philosopher's Stone", "Fantasy", 1997, rowling),
            book("The Metamorphosis",              "Absurdist Fiction", 1915, kafka),
            book("Pride and Prejudice",            "Romance",           1813, austen),
            book("One Hundred Years of Solitude",  "Magical Realism",   1967, marquez),
            book("The Old Man and the Sea",        "Literary Fiction",  1952, hemingway),
            book("Crime and Punishment",           "Psychological",     1866, dostoevsky),
            book("The Stranger",                   "Absurdist Fiction", 1942, camus),
            book("The Adventures of Tom Sawyer",   "Adventure",         1876, twain)
        ));
    }

    private Author save(String name, String nationality, int birthYear) {
        return authorRepository.save(Author.builder()
                .name(name).nationality(nationality).birthYear(birthYear).build());
    }

    private Book book(String title, String genre, int year, Author author) {
        return Book.builder().title(title).genre(genre).publicationYear(year).author(author).build();
    }
}

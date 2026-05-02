package com.library.app.service;

import com.library.app.entity.Author;
import com.library.app.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock private AuthorRepository authorRepository;
    @InjectMocks private AuthorService authorService;

    @Test
    void findAll_delegatesToRepository() {
        Author a = Author.builder().id(1L).name("Orwell").nationality("British").build();
        when(authorRepository.findAll()).thenReturn(List.of(a));

        List<Author> result = authorService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Orwell");
        verify(authorRepository).findAll();
    }

    @Test
    void findById_throwsWhenNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.findById(99L))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("99");
    }

    @Test
    void save_throwsWhenDuplicateName() {
        Author a = Author.builder().name("Orwell").nationality("British").birthYear(1903).build();
        when(authorRepository.existsByNameIgnoreCase("Orwell")).thenReturn(true);

        assertThatThrownBy(() -> authorService.save(a))
            .isInstanceOf(DataIntegrityViolationException.class)
            .hasMessageContaining("Orwell");
        verify(authorRepository, never()).save(any());
    }

    @Test
    void save_persistsWhenNameIsUnique() {
        Author a = Author.builder().name("NewAuthor").nationality("French").birthYear(1950).build();
        when(authorRepository.existsByNameIgnoreCase("NewAuthor")).thenReturn(false);
        when(authorRepository.save(a)).thenReturn(a);

        Author result = authorService.save(a);

        assertThat(result.getName()).isEqualTo("NewAuthor");
        verify(authorRepository).save(a);
    }

    @Test
    void update_modifiesExistingFields() {
        Author existing = Author.builder().id(1L).name("Old Name").nationality("Old").birthYear(1900).build();
        Author updated  = Author.builder().name("New Name").nationality("New").birthYear(1920).build();

        when(authorRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(authorRepository.save(existing)).thenReturn(existing);

        Author result = authorService.update(1L, updated);

        assertThat(result.getName()).isEqualTo("New Name");
        assertThat(result.getNationality()).isEqualTo("New");
        assertThat(result.getBirthYear()).isEqualTo(1920);
    }
}

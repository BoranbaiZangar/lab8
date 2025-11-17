package com.example.lab7.service;

import com.example.lab7.dto.BookDto;
import com.example.lab7.entity.Book;
import com.example.lab7.mapper.BookMapper;
import com.example.lab7.repository.AuthorRepository;
import com.example.lab7.repository.BookRepository;
import com.example.lab7.repository.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;
    private final BookMapper mapper;



    public List<BookDto> findAll() {
        return bookRepository.findAll().stream().map(mapper::toDto).toList();
    }



    public BookDto findById(Long id) {
        return bookRepository.findById(id).map(mapper::toDto).orElseThrow(() -> new RuntimeException("Book not found: " + id));
    }



    @Transactional
    public BookDto create(BookDto dto) {
        if (bookRepository.findByIsbn(dto.getIsbn()).isPresent()) {
            throw new RuntimeException("ISBN already exists: " + dto.getIsbn());
        }
        Book book = mapper.toEntity(dto);
        book.setAuthor(authorRepository.findByName(dto.getAuthor().getName()).orElseGet(() -> authorRepository.save(mapper.dtoToAuthor(dto.getAuthor()))));

        if (dto.getGenres() != null) {
            book.setGenres(dto.getGenres().stream().map(g -> genreRepository.findByName(g.getName()).orElseGet(() -> genreRepository.save(mapper.dtoToGenre(g)))).toList());
        }

        book.setId(null);
        return mapper.toDto(bookRepository.save(book));
    }



    @Transactional
    public BookDto update(Long id, BookDto dto) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found: " + id));
        if (!existing.getIsbn().equals(dto.getIsbn()) &&
                bookRepository.findByIsbn(dto.getIsbn()).isPresent()) {
            throw new RuntimeException("ISBN already exists: " + dto.getIsbn());
        }
        Book updated = mapper.toEntity(dto);
        updated.setId(id);
        updated.setAuthor(authorRepository.findByName(dto.getAuthor().getName()).orElseGet(() -> authorRepository.save(mapper.dtoToAuthor(dto.getAuthor()))));
        if (dto.getGenres() != null) {
            updated.setGenres(dto.getGenres().stream().map(g -> genreRepository.findByName(g.getName()).orElseGet(() -> genreRepository.save(mapper.dtoToGenre(g)))).toList());
        } else {
            updated.setGenres(null);
        }
        return mapper.toDto(bookRepository.save(updated));
    }


    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found: " + id);
        }
        bookRepository.deleteById(id);
    }
}
package com.example.lab7.mapper;

import com.example.lab7.dto.AuthorDto;
import com.example.lab7.dto.BookDto;
import com.example.lab7.dto.GenreDto;
import com.example.lab7.entity.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookDto toDto(Book book);

    Book toEntity(BookDto dto);

    AuthorDto authorToDto(com.example.lab7.entity.Author author);

    com.example.lab7.entity.Author dtoToAuthor(AuthorDto dto);

    GenreDto genreToDto(com.example.lab7.entity.Genre genre);

    com.example.lab7.entity.Genre dtoToGenre(GenreDto dto);
}
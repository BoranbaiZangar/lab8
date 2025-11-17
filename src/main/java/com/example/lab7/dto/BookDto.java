package com.example.lab7.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookDto {

    private Long id;

    @NotBlank(message = "ISBN обязателен")
    @Pattern(regexp = "^\\d{3}-\\d{10}$", message = "ISBN должен быть в формате XXX-XXXXXXXXXX")
    private String isbn;

    @NotBlank(message = "Название обязательно")
    private String title;

    private Integer yearPublished;

    @NotNull(message = "Автор обязателен")
    private AuthorDto author;

    private List<GenreDto> genres;
}
package com.example.rk1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "books")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Book title is required")
    @Size(min = 1, max = 200)
    private String title;

    @NotBlank(message = "ISBN is required")
    @Column(unique = true)
    private String isbn;

    @NotNull
    @Min(value = 1000, message = "Publication year must be at least 1000")
    private Integer publicationYear;

    @ManyToOne
    @JoinColumn(name = "author_id")
    @NotNull(message = "Author is required")
    private Author author;
}

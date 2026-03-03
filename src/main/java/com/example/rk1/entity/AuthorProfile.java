package com.example.rk1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "author_profiles")
@Data
public class AuthorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Biography is required")
    @Column(columnDefinition = "TEXT")
    private String biography;

    @Email(message = "Email should be valid")
    @NotBlank
    @Column(unique = true)
    private String email;

    private String website;

    @OneToOne
    @JoinColumn(name = "author_id", unique = true)
    private Author author;
}

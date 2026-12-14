package com.nitya.LibraryBackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="book")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "title", nullable = false)
    private String title;

    @Column(name= "author", nullable = false)
    private String author;

    @Column(name= "isbn", nullable = false, unique = true)
    private String isbn;

    @Column(name= "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name= "published_date", nullable = false)
    private LocalDate publishedDate;

    @Column(name= "available_copies", nullable = false)
    private Integer availableCopies;
}

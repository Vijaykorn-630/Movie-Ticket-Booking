
package com.vcube.MovieApplicatioapp01.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "movie72")
@Getter
@Setter
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Movie name is required")
    @Column(name = "movie_name", nullable = false)
    private String movieName;

    @NotBlank(message = "Language is required")
    @Column(name = "lanuage")
    private String language;

    @NotBlank(message = "Genre is required")
    @Column(name = "genre")
    private String genre;

    @NotNull(message = "Ticket price is required")
    @DecimalMin(value = "0.01", message = "Price must be positive")
    @Column(name = "Ticketprice")
    private BigDecimal price;

    @NotNull(message = "Total seats is required")
    @Min(value = 1, message = "Minimum one seat is required")
    @Column(name = "total_seats")
    private Integer totalSeats;

    @Column(name = "avalible_seats")
    private Integer availableSeats;
}

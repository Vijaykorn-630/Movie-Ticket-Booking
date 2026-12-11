
package com.vcube.MovieApplicatioapp01.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.dao.DataIntegrityViolationException;

import com.vcube.MovieApplicatioapp01.entity.Movie;
import com.vcube.MovieApplicatioapp01.repo.Movierepo;

import jakarta.validation.Valid;

@Controller
public class MovieController {

    @Autowired
    private Movierepo movierepo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("movies", movierepo.findAll());
        return "index";
    }

    @GetMapping("/movies")
    public String viewMovies(Model model) {
        model.addAttribute("movies", movierepo.findAll());
        return "movies";
    }

    @GetMapping("/movies/add")
    public String addMovie(Model model) {
        model.addAttribute("movie", new Movie());
        return "movie-form";
    }

    @PostMapping("/movies/save")
    public String saveMovie(
            @Valid @ModelAttribute("movie") Movie movie,
            BindingResult result) {

        if (result.hasErrors()) {
            return "movie-form";
        }

        if (movie.getId() == null) {

            movie.setAvailableSeats(movie.getTotalSeats());

        } else {

            Movie existing = movierepo.findById(movie.getId())
                    .orElseThrow();

            int bookedSeats =
                    existing.getTotalSeats()
                    - existing.getAvailableSeats();

            if (movie.getTotalSeats() < bookedSeats) {
                result.rejectValue(
                        "totalSeats",
                        "invalid",
                        "Total seats cannot be less than booked seats"
                );
                return "movie-form";
            }

            movie.setAvailableSeats(
                    movie.getTotalSeats() - bookedSeats
            );
        }

        movierepo.save(movie);

        return "redirect:/movies";
    }

    @GetMapping("/movies/edit/{id}")
    public String editMovie(
            @PathVariable Integer id,
            Model model) {

        Movie movie = movierepo.findById(id)
                .orElseThrow();

        model.addAttribute("movie", movie);

        return "movie-form";
    }

    @PostMapping("/movies/delete/{id}")
    public String deleteMovie(@PathVariable Integer id) {

        try {
            movierepo.deleteById(id);
        } catch (DataIntegrityViolationException ex) {
            return "redirect:/movies?error=booking";
        }

        return "redirect:/movies";
    }
}


package com.vcube.MovieApplicatioapp01.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.MovieApplicatioapp01.entity.Booking;
import com.vcube.MovieApplicatioapp01.entity.Movie;
import com.vcube.MovieApplicatioapp01.repo.Bokkingrepo;
import com.vcube.MovieApplicatioapp01.repo.Movierepo;

import jakarta.transaction.Transactional;

@Service
public class BookingServiceimpl implements BookingService {

    @Autowired
    Movierepo movierepo;

    @Autowired
    Bokkingrepo bookingrepo;

    @Override
    @Transactional
    public Booking bookTicket(Booking booking, Integer id) {

        Movie movie = movierepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Movie not found"));

        // Validate seats
        Integer seats = booking.getSeatsbooked();

        if (seats == null || seats <= 0) {
            throw new IllegalArgumentException(
                    "Please enter a valid number of tickets");
        }

        int requestseats = seats;

        if (movie.getAvailableSeats() == null ||
                requestseats > movie.getAvailableSeats()) {
            throw new IllegalArgumentException(
                    "Only " + movie.getAvailableSeats() + " seats are available");
        }

        // Calculate amount
        BigDecimal totalamount = movie.getPrice()
                .multiply(BigDecimal.valueOf(requestseats));

        // Update available seats
        movie.setAvailableSeats(
                movie.getAvailableSeats() - requestseats);

        booking.setMovie(movie);
        booking.setBookingdate(LocalDateTime.now());
        booking.setTotalamount(totalamount);

        movierepo.save(movie);

        return bookingrepo.save(booking);
    }

    @Override
    @Transactional
    public void cancelTicket(Integer id) {

        Booking booking = bookingrepo.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Booking not found"));

        Movie movie = booking.getMovie();

        movie.setAvailableSeats(
                movie.getAvailableSeats() + booking.getSeatsbooked());

        movierepo.save(movie);
        bookingrepo.delete(booking);
    }
}

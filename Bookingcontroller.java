
package com.vcube.MovieApplicatioapp01.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vcube.MovieApplicatioapp01.Service.BookingService;
import com.vcube.MovieApplicatioapp01.entity.Booking;
import com.vcube.MovieApplicatioapp01.repo.Bokkingrepo;
import com.vcube.MovieApplicatioapp01.repo.Movierepo;

@Controller
public class Bookingcontroller {

    @Autowired
    BookingService bookingservice;

    @Autowired
    Movierepo movierepo;

    @Autowired
    Bokkingrepo bookingrepo;

    @GetMapping("/booking")
    public String viewBooking(Model model) {
        model.addAttribute("bookings", bookingrepo.findAll());
        return "booking";
    }

    @GetMapping("/bookings/add")
    public String showbookingform(
            @RequestParam(required = false) Integer movieId,
            Model model) {

        model.addAttribute("booking", new Booking());
        model.addAttribute("movies", movierepo.findAll());
        model.addAttribute("selectedMovieId", movieId);

        return "booking-form";
    }

    @PostMapping("/bookings/save")
    public String saveBooking(
            @ModelAttribute Booking booking,
            @RequestParam Integer movieId,
            Model model) {

        try {
            bookingservice.bookTicket(booking, movieId);
            return "redirect:/booking";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("booking", booking);
            model.addAttribute("movies", movierepo.findAll());
            model.addAttribute("selectedMovieId", movieId);

            return "booking-form";
        }
    }

    @PostMapping("/bookings/cancel/{id}")
    public String cancelBooking(@PathVariable Integer id) {
        bookingservice.cancelTicket(id);
        return "redirect:/booking";
    }
}

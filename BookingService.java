package com.vcube.MovieApplicatioapp01.Service;

import org.springframework.stereotype.Service;

import com.vcube.MovieApplicatioapp01.entity.Booking;

@Service
public interface BookingService {

	public abstract Booking bookTicket(Booking booking, Integer id);

	public abstract void cancelTicket(Integer id);

}

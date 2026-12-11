package com.vcube.MovieApplicatioapp01.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "bokking72")
@Getter
@Setter
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	Integer id;
	@NotBlank(message = "Customer name is Required")
	@Column(name = "Customer_name")
	String customername;
	@NotNull(message = "mobileno is req")
	@Column(nullable = false)
	String mobileno;
	@NotNull(message = "seats is required")
	@Min(value = 1, message = "seats atleast 1")
	@Column(name = "seats")
	Integer seatsbooked;
	@Column(name = "totalamount")
	BigDecimal Totalamount;
	@Column(name = "booking date")
	LocalDateTime bookingdate;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "movie_id", nullable = false)
	private Movie movie;

}

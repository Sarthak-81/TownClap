package com.fixit.townclap.entity;

import java.time.LocalDateTime;

import com.fixit.townclap.enums.BookingStatus;
import com.fixit.townclap.helper.MutableDetail;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "bookings")
public class BookingDetail extends MutableDetail
{

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "category_id", updatable = false, nullable = false)
	private CategoryDetail categoryDetail;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customer_id", updatable = false, nullable = false)
	private AccountDetail customerDetail;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "service_id", updatable = false, nullable = false)
	private ServiceDetail serviceDetail;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "brand_id", updatable = false, nullable = false)
	private BrandDetail brandDetail;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "assigned_professional_id", updatable = false, nullable = false)
	private AccountDetail professionalDetail;
	
	@Column(name = "amount", nullable = false, updatable = false)
	private Double amount;
	
	@Column(name = "scheduled_on", nullable = false, updatable = false)
	private LocalDateTime scheduledOn;
	
	@Column(nullable = false, updatable = false)
	@Enumerated(EnumType.STRING)
	private BookingStatus status;
	
}

package com.fixit.townclap.entity;

import com.fixit.townclap.enums.PaymentStatus;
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
@Table(name = "payments")
public class PaymentDetail extends MutableDetail
{

	@Column(name = "transaction_id", nullable = false, updatable = false)
	private String transactionId;
	
	@Column(nullable = false, updatable = false)
	private Double amount;
	
	@Column(nullable = false, updatable = false)
	@Enumerated(EnumType.STRING)
	private PaymentStatus status;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "booking_id", updatable = false, nullable = false)
	private BookingDetail bookingDetail;
	
}

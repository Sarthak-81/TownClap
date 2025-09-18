package com.fixit.townclap.entity;

import com.fixit.townclap.helper.MutableDetail;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "services")
public class ServiceDetail extends MutableDetail
{

	@Column(nullable = false, updatable = false)
	private String name;
	
	@Column(nullable = false, updatable = false)
	private String description;
	
	@Column(name = "base_price", nullable = false, updatable = false)
	private Double basePrice;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "category_id", updatable = false, nullable = false)
	private CategoryDetail categoryDetail;
}

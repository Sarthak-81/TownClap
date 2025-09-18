package com.fixit.townclap.entity;

import com.fixit.townclap.helper.MutableDetail;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "brands")
public class BrandDetail extends MutableDetail
{

	@Column(nullable = false, updatable = false)
	private String name;
	
	@Column(nullable = false, updatable = false)
	private String email;
	
	@Column(nullable = false, updatable = false)
	private String mobile;
	
	private String description;
	
	@Column(nullable = false, updatable = false)
	private String address;
	
}

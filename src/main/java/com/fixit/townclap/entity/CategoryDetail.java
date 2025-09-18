package com.fixit.townclap.entity;

import com.fixit.townclap.enums.CategoryType;
import com.fixit.townclap.helper.MutableDetail;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "categories")
public class CategoryDetail extends MutableDetail
{

	@Column(nullable = false, updatable = false)
	@Enumerated(EnumType.STRING)
	private CategoryType name;
	
	@Column(nullable = false, updatable = false)
	private String description;
}

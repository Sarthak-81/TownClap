package com.fixit.townclap.entity;

import com.fixit.townclap.enums.RoleType;
import com.fixit.townclap.helper.MutableDetail;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Table(name = "accounts")
public class AccountDetail extends MutableDetail
{
	
	@Column(nullable = false, updatable = false)
	private String name;
	
	@Column(nullable = false, updatable = false)
	private String email;
	
	@Column(nullable = false, updatable = false)
	private String mobile;
	
	@Column(nullable = false, updatable = false)
	private String password;
	
	@Column(nullable = false, updatable = false)
	@Enumerated(EnumType.STRING)
	private RoleType role;
	
}

package com.fixit.townclap.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse 
{

	@NotBlank
	private String name;
	
	@NotBlank
	private String email;
	
	@NotBlank
	private String mobile;
	
	@NotBlank
	private String password;
	
	@NotBlank
	private String role;
	
}

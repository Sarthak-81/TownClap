package com.fixit.townclap.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record AccountRequest
	(
		@NotBlank String name, 
		@NotBlank String email, 
		@NotBlank String mobile, 
		@NotBlank String password, 
		@NotBlank String role
	) 
{

}

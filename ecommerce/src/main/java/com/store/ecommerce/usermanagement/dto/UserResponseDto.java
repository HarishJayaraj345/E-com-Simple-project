package com.store.ecommerce.usermanagement.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
	
	private String username;
	private String email;
	private String mobileNo;
	
	private LocalDateTime createdAt;

}

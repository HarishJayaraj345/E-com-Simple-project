package com.store.ecommerce.usermanagement.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.store.ecommerce.usermanagement.dto.UserRequestDto;
import com.store.ecommerce.usermanagement.dto.UserResponseDto;
import com.store.ecommerce.usermanagement.mapper.UserMapper;
import com.store.ecommerce.usermanagement.model.User;
import com.store.ecommerce.usermanagement.repository.userRepository;

@Service
public class UserService implements userInterface {

	@Autowired
	private userRepository userRepo;

	@Override
	public UserResponseDto saveUser(UserRequestDto reqDto) {

		User user =UserMapper.toEntity(reqDto);

		User savedUser =userRepo.save(user);

		UserResponseDto resDto = UserMapper.toDto(savedUser);

		return resDto;
	}

	@Override
	public ResponseEntity<UserResponseDto> getUserById(int id) {
		Optional<User> optionalUser =userRepo.findById(id);

		if(optionalUser.isPresent()) {
			User user =	optionalUser.get();
			UserResponseDto resDto =UserMapper.toDto(user);
			return ResponseEntity.ok(resDto);
		} else {
			return ResponseEntity.notFound().build();  // re.status(httpststus.create).body("user not found"); for String
		}
	}

}

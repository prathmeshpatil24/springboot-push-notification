package com.pushNotification.service;

import com.pushNotification.entity.UserCredentials;
import com.pushNotification.repo.UserCredentialsRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

	@Autowired
	private UserCredentialsRepo userCredentialsRepo;

	@Autowired
	private JWTService jwtService;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private PasswordEncoder passwordEncoder;




	// Get employee by specific ID
	public UserCredentials getUserByID(int userId) {
		return userCredentialsRepo.findById(userId).orElseThrow(() -> new RuntimeException("Employee ID not found: " + userId));
	}

	// Get all employees
	public List<UserCredentials> getAllUsers() {
		return userCredentialsRepo.findAll();
	}

	// Update employee by ID
	public UserCredentials updateUserById(int id, UserCredentials userCredentials) {
		UserCredentials existingUser = userCredentialsRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee ID not found: " + id));

        existingUser.setName(userCredentials.getName());
        existingUser.setEmail(userCredentials.getEmail());
		// Add any additional fields you want to update here

		return userCredentialsRepo.save(existingUser);
	}

	// Delete employee by ID
	public void deleteUserById(int userId) {
		UserCredentials emp = userCredentialsRepo.findById(userId).orElseThrow(() -> new RuntimeException("Employee ID not found: " + userId));

		userCredentialsRepo.delete(emp);
		System.out.println("Employee data deleted successfully.");
	}

}

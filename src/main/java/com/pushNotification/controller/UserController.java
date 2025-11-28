package com.pushNotification.controller;

import com.pushNotification.entity.UserCredentials;
import com.pushNotification.repo.UserCredentialsRepo;
import com.pushNotification.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private UserCredentialsRepo userCredentialsRepo;

    @GetMapping("/profile")
    public String getUserProfile(Principal principal) {
        return "Welcome, " + principal.getName();
    }

	@GetMapping("/getUser/{id}")
	public UserCredentials getUserByUd(@PathVariable int id) {
		return userService.getUserByID(id);
	}

	@GetMapping("/getAllUsers")
	public List<UserCredentials> getAllUsers() {
		System.out.println("data fetching");
		return userService.getAllUsers();
	}

	@PutMapping("/updateUser/{id}")
	public UserCredentials updateUser(@PathVariable int id, @RequestBody UserCredentials userCredentials) {
		System.out.println("data updated!");
		return userService.updateUserById(id, userCredentials);
	}

	@DeleteMapping("/deleteUserById/{id}")
	public void deleteUserById(@PathVariable int id) {
		System.out.println("data deleted!");
		userService.deleteUserById(id);
	}
}



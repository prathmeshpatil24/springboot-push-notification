package com.pushNotification.controller;

import com.pushNotification.entity.UserCredentials;
import com.pushNotification.repo.UserCredentialsRepo;
import com.pushNotification.service.AuthService;
import com.pushNotification.service.TokenBlockListService;
import com.pushNotification.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthService authService;

    @Autowired
    private UserCredentialsRepo userCredentialsRepo;

    @Autowired
    private TokenBlockListService blacklistService;

    //register
    @PostMapping("/register")
    public ResponseEntity<String> registerNewUser(@RequestBody UserCredentials userCredentials) {
        System.out.println("Data is comming..");
        if(userCredentialsRepo.findByEmail(userCredentials.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email is already exists!");
        }
        authService.registerNewEmpUser(userCredentials);
        return ResponseEntity.ok("User registered successfully!");

    }

    //login
    @PostMapping("/login")
    public String login(@RequestBody UserCredentials userCredentials) {
        System.out.println("emp:- " + userCredentials);
        // return "success";
        return authService.loginEmpUser(userCredentials);
    }

    //logout logic
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestHeader("Authorization") String header) {
        if (header == null || !header.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body("No token provided");
        }
        String token = header.replace("Bearer ", "").trim();
        System.out.println("token after trim:- " + token );
        authService.logoutEmp(token);
        return ResponseEntity.ok("Logout successful, token invalidated.");
    }
}

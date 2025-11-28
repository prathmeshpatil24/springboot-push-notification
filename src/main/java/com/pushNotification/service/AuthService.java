package com.pushNotification.service;

import com.pushNotification.entity.UserCredentials;
import com.pushNotification.repo.UserCredentialsRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserCredentialsRepo userCredentialsRepo;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Autowired
    private JWTService jwtService;

    @Autowired
    private TokenBlockListService tokenBlockListService;

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    // Save a new employee
    public UserCredentials registerNewEmpUser(UserCredentials userCredentials) {
        // Log that a new employee creation process has started, including their name
        logger.info("Creating emp:{}", userCredentials.getName());

        String encodedPassword = passwordEncoder.encode(userCredentials.getPassword());
        userCredentials.setPassword(encodedPassword);
        // Force secure role
        userCredentials.setRole("USER");

        // Log that the employee is being saved to the database
        logger.info("Saving employee to the database: {}", userCredentials.getName());
        return userCredentialsRepo.save(userCredentials);
    }

    // login logic
    public String loginEmpUser(UserCredentials userCredentials) {
        // Log that the request has reached the verify method
        System.out.println("Data is coming in verify method..");

        // Create a token with email and password from the login request
        //UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(emp.getEmail(), emp.getPassword());
        // Debug log to check what credentials are being wrapped
        //System.out.println(usernamePassword);
        //this is used for testing  UsernamePasswordAuthenticationToken
        System.out.println("========================");
        try {
            // Authenticate the credentials using Spring Security's AuthenticationManager
            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userCredentials.getEmail(), userCredentials.getPassword());

            Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

            System.out.println("authentication:- " + authentication.toString());

            System.out.println(authentication.isAuthenticated());

            // If authentication is successful
            if (authentication.isAuthenticated()) {
                System.out.println("Authentication is done properly...");

                //String stringToken = jwtService.genrateToken(emp.getEmail());
                return jwtService.genrateToken(userCredentials.getEmail());
            }else {
                return "Authentication failed!";
            }
        } catch (Exception e) {
            e.printStackTrace(); // Logs to console
            return "Authentication failed: " + e.getMessage();
        }
    }

    //logout
    public void logoutEmp(String token){
        tokenBlockListService.blockToken(token);
    }


}

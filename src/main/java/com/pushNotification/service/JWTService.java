package com.pushNotification.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTService {

	// Secret key (in-memory for now, move to config/env in production)
	public static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    //Keys.hmacShakeyFor();// Generates a random HS256 key. Use a fixed key in production!


	// Token validity in milliseconds (e.g., 30 minutes)
	private static final long EXPIRATION_TIME = 1000 * 60 * 30;

	 /**
     * Generates JWT token for the given username
     * @param userName the subject of the token (usually email or username)
     * @return JWT token as a string
     */
	public String genrateToken(String userName) {
		// TODO Auto-generated method stub
		Map<String,Object> claims = new HashMap<>();

		// Build and return JWT token
		return Jwts.builder()
				.setClaims(claims)// custom claims (optional)
				.setSubject(userName)// subject (e.g., username)
				.setIssuedAt(new Date(System.currentTimeMillis())) // issue time
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // expiry time
                .signWith(SECRET_KEY)                          // sign with secret key
                .compact(); // generate final compact string token
		//return "efeca29585476069b1dad0789182d1fb";
	}

	 // You can optionally expose this if needed for filters, etc.
    public Key getSigningKey() {
        return SECRET_KEY;
    }


    /**
     * 🔍 Extracts the username/email from the token (stored as subject in token)
     *
     * @param token - JWT token received from client
     * @return subject (usually username/email)
     */
	public String extractUserName(String token) {
		// TODO Auto-generated method stub
		 return Jwts.parserBuilder()
		            .setSigningKey(SECRET_KEY)// provide the secret key
		            .build()
		            .parseClaimsJws(token)// decode and verify the token
		            .getBody()
		            .getSubject();// return the subject (username/email)
	}

	/**
     * ✅ Validates the token:
     * - Is the token's username same as the user trying to access?
     * - Is the token not expired?
     */
	public boolean validateToken(String token, UserDetails userDetails) {

	           String userName = extractUserName(token);// extract from token
	        // must match  and not expired
	           return userName.equals(userDetails.getUsername()) && !isTokenExpired(token);
	}

	 // Checks if token has expired
	private boolean isTokenExpired(String token) {
	    return Jwts.parserBuilder()
	            .setSigningKey(SECRET_KEY)
	            .build()
	            .parseClaimsJws(token)
	            .getBody()
	            .getExpiration() // get expiry date
	            .before(new Date()); // is it before now? = expired
	}
}



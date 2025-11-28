package com.pushNotification.service;

import com.pushNotification.entity.JWTTokenDetails;
import com.pushNotification.repo.JWTTokenDetailsRepo;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import static com.pushNotification.service.JWTService.SECRET_KEY;

@Service
public class TokenBlockListService {

    @Autowired
    private JWTTokenDetailsRepo JWTTokenDetailsRepo;

    //for temp testing
    private final Set<String> blockedTokensSet = new HashSet<>();
    //for production, we use db for this

    public void blockToken(String token){

        //blockedTokensSet.add(token);
        Date expiry = Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();

        JWTTokenDetails JWTTokenDetails = new JWTTokenDetails();
        JWTTokenDetails.setTokenId(token);
        JWTTokenDetails.setDate(expiry);

        JWTTokenDetails saved = JWTTokenDetailsRepo.save(JWTTokenDetails);
        System.out.println(saved.getTokenId());
        System.out.println(saved.getDate());

    }

    public boolean isTokenBlocked(String token){
        return JWTTokenDetailsRepo.findByTokenId(token).isPresent();
    }

    public void deleteExpiredTokens(){
        JWTTokenDetailsRepo.deleteByDateBefore(new Date());
    }

    @Scheduled(fixedRate = 3600000) // runs every hour
    public void cleanUpExpiredTokens() {
        deleteExpiredTokens();
    }


}

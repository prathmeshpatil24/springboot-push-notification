package com.pushNotification.repo;


import com.pushNotification.entity.JWTTokenDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface JWTTokenDetailsRepo extends JpaRepository<JWTTokenDetails, String> {

    Optional<JWTTokenDetails>findByTokenId(String token);

    void deleteByDateBefore(Date now);

}

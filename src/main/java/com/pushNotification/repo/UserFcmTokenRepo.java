package com.pushNotification.repo;

import com.pushNotification.entity.UserFcmToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserFcmTokenRepo extends JpaRepository<UserFcmToken, Integer> {

    boolean existsByFcmTokenAndUser_Id(String fcmToken, Integer userId);
    List<UserFcmToken> findByUser_Id(Integer userId);
    Optional<UserFcmToken> findByFcmToken(String token);
//    List<UserFcmToken> findAll();
    void deleteByFcmToken(String token);

}
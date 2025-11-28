package com.pushNotification.controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.pushNotification.dto.FcmTokenRequest;
import com.pushNotification.dto.NofiticationResponseDto;
import com.pushNotification.entity.UserCredentials;
import com.pushNotification.service.FcmTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/fcm")
public class FcmTokenController {

    @Autowired
    private FcmTokenService fcmTokenService;

    @PostMapping("/save-fcm")
    public ResponseEntity<String> saveFcmToken(
            @RequestBody FcmTokenRequest request,
            Authentication authentication,
            Principal principal) {

      try {
          // Assuming you store username/email in authentication.getName()
          UserCredentials user = (UserCredentials) authentication.getPrincipal();
          Integer userId = user.getId();
          //we can aslo use Principal for getting the current loggend in user and then we get all data of that user
          String message = fcmTokenService.saveFcmToken(userId, request);
          return ResponseEntity.ok(message);
      }catch (Exception ex){
          return ResponseEntity.status(500).body("Error sending notification: " + ex.getMessage());
      }
    }

    @PostMapping("/send-to-user")
    public ResponseEntity<String> sendNotificationToUser(
            @RequestBody NofiticationResponseDto nofiticationResponseDto,
            Authentication authentication
    ) throws FirebaseMessagingException {

        try{
            Integer userId = ((UserCredentials) authentication.getPrincipal()).getId();
            String title = nofiticationResponseDto.getTitle();
            String body = nofiticationResponseDto.getBody();

            fcmTokenService.sendNotificationToUser(userId, title, body);
            return ResponseEntity.ok("Notification sent to your devices successfully!");
        }catch (Exception ex){
            return ResponseEntity.status(500).body("Error sending notification: " + ex.getMessage());
        }
    }


    @PostMapping("/send-to-all")
    public ResponseEntity<String> sendNotificationToAll(
            @RequestBody NofiticationResponseDto nofiticationResponseDto) throws FirebaseMessagingException {
      try{
          String title = nofiticationResponseDto.getTitle();
          String body = nofiticationResponseDto.getBody();

          //fcmTokenService.sendNotificationToAllUser(title, body);
          String stringResponse = fcmTokenService.sendNotificationToAllUsersByMultiCastMessage(title, body);
          //return ResponseEntity.ok("Notification sent to all users successfully!");
          return ResponseEntity.ok(stringResponse);
      }catch (Exception ex){
          return ResponseEntity.status(500).body("Error sending notification: " + ex.getMessage());
      }
    }
}

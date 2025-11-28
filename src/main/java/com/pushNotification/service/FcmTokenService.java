package com.pushNotification.service;

import com.google.firebase.messaging.*;
import com.pushNotification.dto.FcmTokenRequest;
import com.pushNotification.entity.UserCredentials;
import com.pushNotification.entity.UserFcmToken;
import com.pushNotification.repo.UserCredentialsRepo;
import com.pushNotification.repo.UserFcmTokenRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class FcmTokenService {


    @Autowired
    private UserCredentialsRepo userCredentialsRepo;

    @Autowired
    private UserFcmTokenRepo userFcmTokenRepo;

    public String saveFcmToken(Integer userId, FcmTokenRequest fcmTokenRequest){
        String fcmToken = fcmTokenRequest.getFcmToken();
        boolean existsByFcmTokenAndUserId = userFcmTokenRepo.existsByFcmTokenAndUser_Id(fcmToken, userId);

        if (!existsByFcmTokenAndUserId) {
            UserCredentials user = userCredentialsRepo.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            UserFcmToken userFcmToken = new UserFcmToken();
            userFcmToken.setFcmToken(fcmTokenRequest.getFcmToken());
            userFcmToken.setDeviceInfo(fcmTokenRequest.getDeviceInfo());
            userFcmToken.setCreatedAt(new Date());

            userFcmToken.setUser(user);
            userFcmTokenRepo.save(userFcmToken);
            return "FCM token saved successfully!";
        }
        return "FCM token already exists.";
    }

    //send notification to only one device at one time of that user
    //limitations:- here this will not work, Each logged-in user can have multiple tokens (e.g. phone, tablet, web browser).
    public String sendNotification(String token, String title, String body) throws FirebaseMessagingException {
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        Message message = Message.builder()
                .setToken(token)
                .putData("timestamp", String.valueOf(System.currentTimeMillis()))
                .setNotification(notification)
                .build();
        try{
            String sendNotificationResponse = FirebaseMessaging.getInstance().send(message);
            System.out.println("Message sent Successfully:- " + sendNotificationResponse);
            return sendNotificationResponse;
        } catch (Exception e) {
            System.out.println("Message failed to send" + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }
//
//    //here this will solve the problem we can send notifications multiple devices of that user only
    public void sendNotificationToUser(Integer userId, String title, String body) throws FirebaseMessagingException {
        //get tokens of individual user which has loggin on multiple devices
        List<String> userPerTokenList = userFcmTokenRepo.findByUser_Id(userId)
                .stream()
                .map(UserFcmToken::getFcmToken)
                .filter(token -> token != null && !token.isEmpty())
                .toList();

        for (String token : userPerTokenList) {
            sendNotification(token, title, body);
        }
    }

    //all fcm token send notifications
    //note:- slow as compare to MultiCaseMessage
//    public void sendNotificationToAllUser(String title, String body) throws FirebaseMessagingException{
//        List<UserFcmToken> allFcmTokenUser = userFcmTokenRepo.findAll();
//       try{
//           for (UserFcmToken userFcmToken:allFcmTokenUser){
//               sendNotification(userFcmToken.getFcmToken(),title,body);
//           }
//       }catch (Exception ex){
//           System.out.println("Message failed to send" + ex.getMessage());
//       }
//    }

    public String sendNotificationToAllUsersByMultiCastMessage(String title, String body) throws FirebaseMessagingException {

        //getting all tokens from db
        List<String>allFcmTokenUser = userFcmTokenRepo.findAll()
                .stream()
                .map(UserFcmToken::getFcmToken)
                .filter(token-> token!=null && !token.isEmpty())
                .toList();

        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        MulticastMessage multicastMessage = MulticastMessage.builder()
                .addAllTokens(allFcmTokenUser)
                .putData("timestamp", String.valueOf(System.currentTimeMillis()))
                .setNotification(notification)
                .build();

        try{

            BatchResponse batchResponse = FirebaseMessaging.getInstance().sendMulticast(multicastMessage);

            int successCount = batchResponse.getSuccessCount();
            int failureCount = batchResponse.getFailureCount();

            // Log details of each response (optional)
            List<SendResponse> responses = batchResponse.getResponses();
            for (int i = 0; i < responses.size(); i++) {
                SendResponse response = responses.get(i);

                if (response.isSuccessful()) {
                    System.out.println("Message sent to token: " + allFcmTokenUser.get(i));
                } else {
                    System.out.println("Failed for token: " + allFcmTokenUser.get(i) +
                            " Error: " + response.getException().getMessage());
                }
            }

            return "Notification sent successfully. Success: " + successCount + ", Failed: " + failureCount;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to send multicast message: " + e.getMessage());
        }
    }
}

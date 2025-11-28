package com.pushNotification.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

import java.io.FileInputStream;
import java.io.IOException;

@Configuration
public class FirebaseConfig {

    @PostConstruct
    public void initialize() throws IOException {

        //FIREBASE_CONFIG_PATH saved in Intellij env
//        String firebaseConfigPath = System.getenv("FIREBASE_CONFIG_PATH");
//
//        if (firebaseConfigPath == null || firebaseConfigPath.isEmpty()) {
//            throw new IllegalStateException("Firebase config path is not set in environment variables!");
//        }else {
//            System.out.println("Firebase configuration file get successfully from intellij ");
//        }

        try {
            FileInputStream serviceAccount =
                    new FileInputStream("src/main/resources/upzyne-86f21-firebase-adminsdk-fbsvc-f8090aa959.json");

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                System.out.println("Firebase initialized successfully!");
            }
        } catch (IOException e) {
            System.out.println("Failed to load Firebase credentials");
            e.printStackTrace();
        }
    }
}

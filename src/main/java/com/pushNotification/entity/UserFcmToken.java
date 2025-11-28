package com.pushNotification.entity;


import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "userFcmToken")
public class UserFcmToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String fcmToken;

    private String deviceInfo;

    private Date createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserCredentials user;

    public UserFcmToken() {
    }

    public UserFcmToken(Integer id, String fcmToken, String deviceInfo, Date createdAt) {
        this.id = id;
        this.fcmToken = fcmToken;
        this.deviceInfo = deviceInfo;
        this.createdAt = createdAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public UserCredentials getUser() {
        return user;
    }

    public void setUser(UserCredentials user) {
        this.user = user;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public String getDeviceInfo() {
        return deviceInfo;
    }

    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }

    @Override
    public String toString() {
        return "UserFcmToken{" +
                "id=" + id +
                ", fcmToken='" + fcmToken + '\'' +
                ", deviceInfo='" + deviceInfo + '\'' +
                ", createdAt=" + createdAt +
                ", user=" + user +
                '}';
    }
}

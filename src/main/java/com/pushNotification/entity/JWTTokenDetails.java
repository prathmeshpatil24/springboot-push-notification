package com.pushNotification.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "jwtTokenDetails")
public class JWTTokenDetails {

    @Id
    private String tokenId;
    private Date date;

    public JWTTokenDetails() {
    }

    public JWTTokenDetails(String tokenId, Date date) {
        this.tokenId = tokenId;
        this.date = date;
    }

    public String getTokenId() {
        return tokenId;
    }

    public void setTokenId(String tokenId) {
        this.tokenId = tokenId;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }


}

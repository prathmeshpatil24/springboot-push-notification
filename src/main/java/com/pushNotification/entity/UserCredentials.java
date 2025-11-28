package com.pushNotification.entity;

import jakarta.persistence.*;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "userCredentials")
public class UserCredentials {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private String email;
    private String password;
    private String address;
    private String role;
    private String mobileNo;
    private Date createdAt;
    private Date updatedAt;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    private List<UserFcmToken>userFcmTokenList= new ArrayList<>();


    public UserCredentials(){}

	public UserCredentials(Integer id,
                           String name,
                           String email,
                           String password,
                           String address,
                           String role,
                           String mobileNo,
                           Date createdAt,
                           Date updatedAt) {
		this.id = id;
		this.name = name;
		this.email = email;
        this.password = password;
        this.address = address;
        this.mobileNo = mobileNo;
        this.role=role;
        this.createdAt= createdAt;
        this.updatedAt = updatedAt;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<UserFcmToken> getUserFcmTokenList() {
        return userFcmTokenList;
    }

    public void setUserFcmTokenList(List<UserFcmToken> userFcmTokenList) {
        this.userFcmTokenList = userFcmTokenList;
    }

    @Override
    public String toString() {
        return "UserCredentials{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", address='" + address + '\'' +
                ", role='" + role + '\'' +
                ", mobileNo='" + mobileNo + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", userFcmTokenList=" + userFcmTokenList +
                '}';
    }
}

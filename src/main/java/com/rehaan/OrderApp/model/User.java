package com.rehaan.OrderApp.model;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class User {

    private int uid;

    private String name;

    private String email;

    private String phoneNo;

    public User() {
    }

    public User(
            int uid,
            String name,
            String email,
            String phoneNo) {

        this.uid = uid;
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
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

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
}
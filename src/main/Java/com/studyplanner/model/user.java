package com.studyplanner.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class user {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String password;

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // 🔥 IMPORTANT FIX
    public String getPassword() {
        return password;
    }

    // 🔥 IMPORTANT
    public void setPassword(String password) {
        this.password = password;
    }
}
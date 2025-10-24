/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas.Model;

import java.time.LocalDateTime;


public class PasswordResetToken {
    private String email;
    private String token;
    private LocalDateTime expirationTime;

    public PasswordResetToken(String email, String token, LocalDateTime expirationTime) {
        this.email = email;
        this.token = token;
        this.expirationTime = expirationTime;
    }

    public String getEmail() { 
        return email; 
    }
    public String getToken() { 
        return token; 
    }
    public LocalDateTime getExpirationTime() { 
        return expirationTime; 
    }
    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expirationTime);
    }
}
package com.example.bookingservice.dto;

import java.math.BigDecimal;

public class UserDTO {

    private Long id;
    private String username;
    private String password;
    private String role;
    private String profession;
    private BigDecimal walletBalance;

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public String getProfession() {
        return profession;
    }

    public BigDecimal getWalletBalance() {
        return walletBalance;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public void setWalletBalance(BigDecimal walletBalance) {
        this.walletBalance = walletBalance;
    }
}

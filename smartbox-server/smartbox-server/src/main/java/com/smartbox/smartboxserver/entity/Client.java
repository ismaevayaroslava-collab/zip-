package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "client")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Client_ID")
    private Integer clientId;

    @Column(name = "FullName", nullable = false, length = 100)
    private String fullName;

    @Column(name = "Phone", nullable = false, length = 20, unique = true)
    private String phone;

    @Column(name = "Email", length = 100, unique = true)
    private String email;

    @Column(name = "Address", length = 255)
    private String address;

    @Column(name = "PassportData", nullable = false, length = 20)
    private String passportData;

    @Column(name = "PasswordHash", nullable = false, length = 255)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "Role", length = 10)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(name = "ThemePreference", length = 10)
    private ThemePreference themePreference;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    // Enum для роли
    public enum Role {
        client, admin
    }

    // Enum для темы
    public enum ThemePreference {
        dark, light
    }

    public Client() {
    }

    public Client(String fullName, String phone, String email, String address,
                  String passportData, String passwordHash, Role role) {
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.passportData = passportData;
        this.passwordHash = passwordHash;
        this.role = role;
        this.themePreference = ThemePreference.dark;
        this.createdAt = LocalDateTime.now();
    }

    // Геттеры и сеттеры
    public Integer getClientId() { return clientId; }
    public void setClientId(Integer clientId) { this.clientId = clientId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPassportData() { return passportData; }
    public void setPassportData(String passportData) { this.passportData = passportData; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public ThemePreference getThemePreference() { return themePreference; }
    public void setThemePreference(ThemePreference themePreference) { this.themePreference = themePreference; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
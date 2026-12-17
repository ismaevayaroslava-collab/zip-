
package com.smartbox.smartboxserver.dto;

import com.smartbox.smartboxserver.entity.Client;
import java.time.LocalDateTime;

public class ClientResponse {

    private Integer clientId;
    private String fullName;
    private String phone;
    private String email;
    private String address;
    private String role;
    private String themePreference;
    private LocalDateTime createdAt;

    public ClientResponse(Client client) {
        this.clientId = client.getClientId();
        this.fullName = client.getFullName();
        this.phone = client.getPhone();
        this.email = client.getEmail();
        this.address = client.getAddress();

        this.role = client.getRole() != null
                ? client.getRole().name() : null;

        this.themePreference =
                client.getThemePreference() != null
                        ? client.getThemePreference().name() : null;

        this.createdAt = client.getCreatedAt();
    }

    public Integer getClientId() {
        return clientId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getRole() {
        return role;
    }

    public String getThemePreference() {
        return themePreference;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}

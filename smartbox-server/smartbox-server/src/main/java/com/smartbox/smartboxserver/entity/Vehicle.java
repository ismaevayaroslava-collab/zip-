package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Vehicle_ID")
    private Integer vehicleId;

    @Column(name = "Brand", nullable = false, length = 50)
    private String brand;

    @Column(name = "Model", nullable = false, length = 100)
    private String model;

    @Column(name = "Dimensions", nullable = false, length = 30)
    private String dimensions;

    @Column(name = "Weight", nullable = false)
    private Integer weight;

    @Column(name = "Year", nullable = false)
    private Integer year;

    @ManyToOne
    @JoinColumn(name = "Client_ID", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "VehicleType_ID", nullable = false)
    private VehicleType vehicleType;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    public Vehicle() {
    }

    // Геттеры и сеттеры
    public Integer getVehicleId() { return vehicleId; }
    public void setVehicleId(Integer vehicleId) { this.vehicleId = vehicleId; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getDimensions() { return dimensions; }
    public void setDimensions(String dimensions) { this.dimensions = dimensions; }

    public Integer getWeight() { return weight; }
    public void setWeight(Integer weight) { this.weight = weight; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public VehicleType getVehicleType() { return vehicleType; }
    public void setVehicleType(VehicleType vehicleType) { this.vehicleType = vehicleType; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
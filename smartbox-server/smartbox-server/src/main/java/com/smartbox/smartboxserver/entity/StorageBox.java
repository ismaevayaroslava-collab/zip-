package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "storagebox")
public class StorageBox {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Box_ID")
    private Integer boxId;

    @Column(name = "BoxNumber", nullable = false, length = 10)
    private String boxNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "BoxType", nullable = false)
    private BoxType boxType;

    @Column(name = "Area", nullable = false, precision = 5, scale = 2)
    private BigDecimal area;

    @Column(name = "MaxVehicles", nullable = false)
    private Integer maxVehicles;

    @Column(name = "PricePerMonth", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerMonth;

    @Column(name = "PricePerSeason", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerSeason;

    @Column(name = "PricePerYear", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerYear;

    @ManyToOne
    @JoinColumn(name = "Status_ID", nullable = false)
    private BoxStatus status;

    @ManyToOne
    @JoinColumn(name = "Tariff_ID", nullable = false)
    private Tariff tariff;

    @ManyToOne
    @JoinColumn(name = "VehicleType_ID")
    private VehicleType vehicleType;

    @Column(name = "CurrentTemperature", precision = 4, scale = 1)
    private BigDecimal currentTemperature;

    @Column(name = "CurrentHumidity")
    private Integer currentHumidity;

    @Column(name = "TargetTemperature", precision = 4, scale = 1)
    private BigDecimal targetTemperature;

    @Enumerated(EnumType.STRING)
    @Column(name = "DoorStatus")
    private DoorStatus doorStatus;

    @Column(name = "HasCamera")
    private Boolean hasCamera;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    public enum BoxType {
        motorcycle, atv, snowmobile, universal
    }

    public enum DoorStatus {
        locked, unlocked, open
    }

    public StorageBox() {
    }

    public Integer getBoxId() { return boxId; }
    public void setBoxId(Integer boxId) { this.boxId = boxId; }

    public String getBoxNumber() { return boxNumber; }
    public void setBoxNumber(String boxNumber) { this.boxNumber = boxNumber; }

    public BoxType getBoxType() { return boxType; }
    public void setBoxType(BoxType boxType) { this.boxType = boxType; }

    public BigDecimal getArea() { return area; }
    public void setArea(BigDecimal area) { this.area = area; }

    public Integer getMaxVehicles() { return maxVehicles; }
    public void setMaxVehicles(Integer maxVehicles) { this.maxVehicles = maxVehicles; }

    public BigDecimal getPricePerMonth() { return pricePerMonth; }
    public void setPricePerMonth(BigDecimal pricePerMonth) { this.pricePerMonth = pricePerMonth; }

    public BigDecimal getPricePerSeason() { return pricePerSeason; }
    public void setPricePerSeason(BigDecimal pricePerSeason) { this.pricePerSeason = pricePerSeason; }

    public BigDecimal getPricePerYear() { return pricePerYear; }
    public void setPricePerYear(BigDecimal pricePerYear) { this.pricePerYear = pricePerYear; }

    public BoxStatus getStatus() { return status; }
    public void setStatus(BoxStatus status) { this.status = status; }

    public Tariff getTariff() { return tariff; }
    public void setTariff(Tariff tariff) { this.tariff = tariff; }

    public VehicleType getVehicleType() { return vehicleType; }
    public void setVehicleType(VehicleType vehicleType) { this.vehicleType = vehicleType; }

    public BigDecimal getCurrentTemperature() { return currentTemperature; }
    public void setCurrentTemperature(BigDecimal currentTemperature) { this.currentTemperature = currentTemperature; }

    public Integer getCurrentHumidity() { return currentHumidity; }
    public void setCurrentHumidity(Integer currentHumidity) { this.currentHumidity = currentHumidity; }

    public BigDecimal getTargetTemperature() { return targetTemperature; }
    public void setTargetTemperature(BigDecimal targetTemperature) { this.targetTemperature = targetTemperature; }

    public DoorStatus getDoorStatus() { return doorStatus; }
    public void setDoorStatus(DoorStatus doorStatus) { this.doorStatus = doorStatus; }

    public Boolean getHasCamera() { return hasCamera; }
    public void setHasCamera(Boolean hasCamera) { this.hasCamera = hasCamera; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
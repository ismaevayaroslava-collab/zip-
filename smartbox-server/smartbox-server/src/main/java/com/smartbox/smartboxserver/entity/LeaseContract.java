package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "leasecontract")
public class LeaseContract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Contract_ID")
    private Integer contractId;

    @Column(name = "StartDate", nullable = false)
    private LocalDate startDate;

    @Column(name = "EndDate")
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "RentalPeriod", nullable = false)
    private RentalPeriod rentalPeriod;

    @Column(name = "TotalPrice", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @ManyToOne
    @JoinColumn(name = "Status_ID", nullable = false)
    private ContractStatus status;

    @ManyToOne
    @JoinColumn(name = "Vehicle_ID", nullable = false)
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "Box_ID")
    private StorageBox box;

    @Column(name = "AccessCode", length = 50)
    private String accessCode;

    @Column(name = "AutoRenewal")
    private Boolean autoRenewal;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    public enum RentalPeriod {
        month, season, year
    }

    public LeaseContract() {
    }

    public Integer getContractId() { return contractId; }
    public void setContractId(Integer contractId) { this.contractId = contractId; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public RentalPeriod getRentalPeriod() { return rentalPeriod; }
    public void setRentalPeriod(RentalPeriod rentalPeriod) { this.rentalPeriod = rentalPeriod; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public ContractStatus getStatus() { return status; }
    public void setStatus(ContractStatus status) { this.status = status; }

    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    public StorageBox getBox() { return box; }
    public void setBox(StorageBox box) { this.box = box; }

    public String getAccessCode() { return accessCode; }
    public void setAccessCode(String accessCode) { this.accessCode = accessCode; }

    public Boolean getAutoRenewal() { return autoRenewal; }
    public void setAutoRenewal(Boolean autoRenewal) { this.autoRenewal = autoRenewal; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
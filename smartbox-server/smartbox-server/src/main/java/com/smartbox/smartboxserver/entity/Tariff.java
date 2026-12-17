package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tariff")
public class Tariff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Tariff_ID")
    private Integer tariffId;

    @Column(name = "TariffName", nullable = false, length = 100)
    private String tariffName;

    @Column(name = "MonthlyPrice", nullable = false, precision = 10, scale = 2)
    private BigDecimal monthlyPrice;

    @Column(name = "Description", columnDefinition = "TEXT")
    private String description;

    public Tariff() {
    }

    public Tariff(String tariffName, BigDecimal monthlyPrice, String description) {
        this.tariffName = tariffName;
        this.monthlyPrice = monthlyPrice;
        this.description = description;
    }

    public Integer getTariffId() { return tariffId; }
    public void setTariffId(Integer tariffId) { this.tariffId = tariffId; }

    public String getTariffName() { return tariffName; }
    public void setTariffName(String tariffName) { this.tariffName = tariffName; }

    public BigDecimal getMonthlyPrice() { return monthlyPrice; }
    public void setMonthlyPrice(BigDecimal monthlyPrice) { this.monthlyPrice = monthlyPrice; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
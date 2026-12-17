package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "paymentstatus")
public class PaymentStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Status_ID")
    private Integer statusId;

    @Column(name = "StatusName", nullable = false, length = 30)
    private String statusName;

    public PaymentStatus() {
    }

    public PaymentStatus(String statusName) {
        this.statusName = statusName;
    }

    public Integer getStatusId() {
        return statusId;
    }

    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }
}
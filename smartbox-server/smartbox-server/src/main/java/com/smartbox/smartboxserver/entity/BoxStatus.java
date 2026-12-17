package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "boxstatus")
public class BoxStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Status_ID")
    private Integer statusId;

    @Column(name = "StatusName", nullable = false, length = 30)
    private String statusName;

    // Конструкторы
    public BoxStatus() {
    }

    public BoxStatus(String statusName) {
        this.statusName = statusName;
    }

    // Геттеры и сеттеры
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
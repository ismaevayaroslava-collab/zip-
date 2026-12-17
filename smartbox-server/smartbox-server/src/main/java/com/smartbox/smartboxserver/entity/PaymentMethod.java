package com.smartbox.smartboxserver.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "paymentmethod")
public class PaymentMethod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Method_ID")
    private Integer methodId;

    @Column(name = "MethodName", nullable = false, length = 30)
    private String methodName;

    public PaymentMethod() {
    }

    public PaymentMethod(String methodName) {
        this.methodName = methodName;
    }

    public Integer getMethodId() {
        return methodId;
    }

    public void setMethodId(Integer methodId) {
        this.methodId = methodId;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }
}
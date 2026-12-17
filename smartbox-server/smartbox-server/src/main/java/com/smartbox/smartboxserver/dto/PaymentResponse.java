
package com.smartbox.smartboxserver.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PaymentResponse {

    private Integer paymentId;
    private LocalDate paymentDate;
    private BigDecimal amount;
    private String methodName;
    private String statusName;

    public PaymentResponse() {
    }

    public PaymentResponse(
            Integer paymentId,
            LocalDate paymentDate,
            BigDecimal amount,
            String methodName,
            String statusName
    ) {
        this.paymentId = paymentId;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.methodName = methodName;
        this.statusName = statusName;
    }

    public Integer getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Integer paymentId) {
        this.paymentId = paymentId;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }
}

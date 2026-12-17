
package com.smartbox.smartboxserver.service;

import com.smartbox.smartboxserver.dto.PaymentResponse;
import com.smartbox.smartboxserver.entity.Payment;
import com.smartbox.smartboxserver.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    // Получить платежи конкретного клиента
    @Transactional(readOnly = true)
    public List<PaymentResponse> getPaymentsByClient(
            Integer clientId
    ) {

        List<Payment> payments =
                paymentRepository
                        .findByContract_Vehicle_Client_ClientIdOrderByPaymentDateDesc(
                                clientId
                        );

        return payments.stream()
                .map(payment -> new PaymentResponse(
                        payment.getPaymentId(),
                        payment.getPaymentDate(),
                        payment.getAmount(),

                        payment.getMethod() != null
                                ? payment.getMethod().getMethodName()
                                : "Не указан",

                        payment.getStatus() != null
                                ? payment.getStatus().getStatusName()
                                : "Не указан"
                ))
                .toList();
    }
}

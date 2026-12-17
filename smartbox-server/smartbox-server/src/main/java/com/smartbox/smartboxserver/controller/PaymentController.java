
package com.smartbox.smartboxserver.controller;

import com.smartbox.smartboxserver.dto.PaymentResponse;
import com.smartbox.smartboxserver.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Получить историю платежей конкретного клиента
    @GetMapping("/client/{clientId}")
    public List<PaymentResponse> getPaymentsByClient(
            @PathVariable Integer clientId
    ) {

        return paymentService.getPaymentsByClient(clientId);
    }
}

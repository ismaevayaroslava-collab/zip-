
package com.smartbox.smartboxserver.repository;

import com.smartbox.smartboxserver.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository
        extends JpaRepository<Payment, Integer> {

    // Найти платежи по договору
    List<Payment> findByContract_ContractId(
            Integer contractId
    );

    // Найти все платежи конкретного клиента
    List<Payment>
    findByContract_Vehicle_Client_ClientIdOrderByPaymentDateDesc(
            Integer clientId
    );
}

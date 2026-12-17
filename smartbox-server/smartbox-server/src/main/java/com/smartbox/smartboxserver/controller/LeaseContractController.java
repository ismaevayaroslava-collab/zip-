package com.smartbox.smartboxserver.controller;

import com.smartbox.smartboxserver.entity.LeaseContract;
import com.smartbox.smartboxserver.service.LeaseContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/contracts")
@CrossOrigin(origins = "*")
public class LeaseContractController {

    @Autowired
    private LeaseContractService leaseContractService;

    // Получить все договоры
    @GetMapping
    public List<LeaseContract> getAllContracts() {
        return leaseContractService.getAllContracts();
    }

    // Получить договор по ID
    @GetMapping("/{id}")
    public ResponseEntity<LeaseContract> getContractById(@PathVariable Integer id) {
        Optional<LeaseContract> contract = leaseContractService.getContractById(id);
        return contract.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Получить активные договоры клиента
    @GetMapping("/client/{clientId}/active")
    public List<LeaseContract> getActiveContractsByClient(@PathVariable Integer clientId) {
        return leaseContractService.getActiveContractsByClient(clientId);
    }

    // Создать новый договор (бронирование)
    @PostMapping
    public ResponseEntity<LeaseContract> createContract(@RequestBody LeaseContract contract) {
        LeaseContract newContract = leaseContractService.createContract(contract);
        return ResponseEntity.ok(newContract);
    }

    // Обновить договор
    @PutMapping("/{id}")
    public ResponseEntity<LeaseContract> updateContract(@PathVariable Integer id, @RequestBody LeaseContract contract) {
        try {
            LeaseContract updatedContract = leaseContractService.updateContract(id, contract);
            return ResponseEntity.ok(updatedContract);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Удалить договор
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContract(@PathVariable Integer id) {
        try {
            leaseContractService.deleteContract(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
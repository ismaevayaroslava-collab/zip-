package com.smartbox.smartboxserver.service;

import com.smartbox.smartboxserver.entity.LeaseContract;
import com.smartbox.smartboxserver.repository.LeaseContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeaseContractService {

    @Autowired
    private LeaseContractRepository leaseContractRepository;

    // Получить все договоры
    public List<LeaseContract> getAllContracts() {
        return leaseContractRepository.findAll();
    }

    // Получить договор по ID
    public Optional<LeaseContract> getContractById(Integer id) {
        return leaseContractRepository.findById(id);
    }

    // Получить активные договоры клиента
    public List<LeaseContract> getActiveContractsByClient(Integer clientId) {
        return leaseContractRepository.findByVehicle_Client_ClientIdAndStatus_StatusName(clientId, "Активен");
    }

    // Создать новый договор
    public LeaseContract createContract(LeaseContract contract) {
        return leaseContractRepository.save(contract);
    }

    // Обновить договор
    public LeaseContract updateContract(Integer id, LeaseContract contractDetails) {
        LeaseContract contract = leaseContractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Договор не найден"));

        contract.setStartDate(contractDetails.getStartDate());
        contract.setEndDate(contractDetails.getEndDate());
        contract.setRentalPeriod(contractDetails.getRentalPeriod());
        contract.setTotalPrice(contractDetails.getTotalPrice());
        contract.setStatus(contractDetails.getStatus());

        return leaseContractRepository.save(contract);
    }

    // Удалить договор
    public void deleteContract(Integer id) {
        LeaseContract contract = leaseContractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Договор не найден"));
        leaseContractRepository.delete(contract);
    }
}
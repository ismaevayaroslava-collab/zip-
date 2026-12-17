package com.smartbox.smartboxserver.repository;

import com.smartbox.smartboxserver.entity.LeaseContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaseContractRepository extends JpaRepository<LeaseContract, Integer> {

    // Найти активные договоры клиента
    List<LeaseContract> findByVehicle_Client_ClientIdAndStatus_StatusName(Integer clientId, String statusName);

    // Найти договоры по боксу
    List<LeaseContract> findByBox_BoxId(Integer boxId);
}
package com.smartbox.smartboxserver.repository;

import com.smartbox.smartboxserver.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    // Найти всю технику клиента
    List<Vehicle> findByClient_ClientId(Integer clientId);
}
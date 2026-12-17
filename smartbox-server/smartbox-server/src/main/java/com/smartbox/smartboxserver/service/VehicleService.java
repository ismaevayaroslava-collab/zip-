
package com.smartbox.smartboxserver.service;

import com.smartbox.smartboxserver.entity.Vehicle;
import com.smartbox.smartboxserver.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    // Получить всю технику конкретного клиента
    public List<Vehicle> getVehiclesByClient(Integer clientId) {
        return vehicleRepository.findByClient_ClientId(clientId);
    }
}

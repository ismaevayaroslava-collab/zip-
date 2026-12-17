
package com.smartbox.smartboxserver.controller;

import com.smartbox.smartboxserver.entity.Vehicle;
import com.smartbox.smartboxserver.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // Получить технику конкретного клиента
    @GetMapping("/client/{clientId}")
    public List<Vehicle> getVehiclesByClient(
            @PathVariable Integer clientId) {

        return vehicleService.getVehiclesByClient(clientId);
    }
}

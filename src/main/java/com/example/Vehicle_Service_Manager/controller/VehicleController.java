package com.example.Vehicle_Service_Manager.controller;

import com.example.Vehicle_Service_Manager.model.Vehicle;
import com.example.Vehicle_Service_Manager.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    @Autowired
    private VehicleRepository vehicleRepository;


    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }
    

    @GetMapping("/year/{year}")
    public ResponseEntity<List<Vehicle>> getVehiclesByYear(@PathVariable Integer year) {
        List<Vehicle> vehicles = vehicleRepository.findByServiceYear(year);
        return ResponseEntity.ok(vehicles);
    }

    @GetMapping("/type/{id}")
    public ResponseEntity<String> getVehicleType(@PathVariable Long id) {
        String type = vehicleRepository.findVehicleTypeByServiceId(id);
        return (type != null) ? ResponseEntity.ok(type) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/year/{year}")
    public ResponseEntity<String> deleteByYear(@PathVariable Integer year) {
        int deleted = vehicleRepository.deleteAllByServiceYear(year);
        
        if (deleted > 0) {
            return ResponseEntity.ok("Successfully deleted " + deleted + " records for service year " + year + ".");
        } else {
            return ResponseEntity.ok("No records were found to delete for service year " + year + ".");
        }
    }
}
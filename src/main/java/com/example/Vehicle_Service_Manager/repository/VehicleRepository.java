package com.example.Vehicle_Service_Manager.repository;

import com.example.Vehicle_Service_Manager.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("SELECT v FROM Vehicle v WHERE v.serviceYear = :year")
    List<Vehicle> findByServiceYear(@Param("year") int year);

    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :id")
    String findVehicleTypeByServiceId(@Param("id") Long id);

    @Transactional 
    @Modifying     
    @Query("DELETE FROM Vehicle v WHERE v.serviceYear = :year")
    int deleteAllByServiceYear(@Param("year") int year); 
}
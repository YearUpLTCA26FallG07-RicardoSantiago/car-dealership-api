package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

public List<Vehicle> findByMake(String make);

public List<Vehicle> findByModel(String model);

    List<Vehicle> findByColor(String color);

    List<Vehicle> findByType(String type);
}

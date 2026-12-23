package com.pluralsight.dealership.services;

import com.pluralsight.dealership.repositories.VehicleRepository;
import org.springframework.stereotype.Service;
import com.pluralsight.dealership.models.Vehicle;
import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;

    }

    public Vehicle addVehicle(Vehicle vehicle) {

        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Vehicle getVehicleByVin(Integer vin) {
        return vehicleRepository.findById(vin).orElseThrow( () -> new RuntimeException("Vehicle VIN: " + vin + " was not found."));
    }

    public void deleteVehicle(Integer vin) {
        getVehicleByVin(vin);
        vehicleRepository.deleteById(vin);
    }

    public Vehicle updateVehicle (Integer vin, Vehicle vehicle) {

        Vehicle currentVehicle = getVehicleByVin(vin);

        currentVehicle.setYear(vehicle.getYear());
        currentVehicle.setMake(vehicle.getMake());
        currentVehicle.setModel(vehicle.getModel());
        currentVehicle.setType(vehicle.getType());
        currentVehicle.setColor(vehicle.getColor());
        currentVehicle.setOdometer(vehicle.getOdometer());
        currentVehicle.setPrice(vehicle.getPrice());

        return vehicleRepository.save(currentVehicle);
    }

    public List<Vehicle> getVehiclesByMake(String make) {
        return vehicleRepository.findByMake(make);
    }

    public List<Vehicle> getVehiclesByModel(String model ) {
        return vehicleRepository.findByModel(model);
    }

    public List<Vehicle> getVehiclesByColor(String color ) {
        return vehicleRepository.findByColor(color);
    }

    public List<Vehicle> getVehiclesByType(String type ) {
        return vehicleRepository.findByType(type);
    }
}

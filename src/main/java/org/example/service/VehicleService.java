package org.example.service;

import org.example.model.Driver;
import org.example.model.Vehicle;
import org.example.repository.DriverRepository;
import org.example.repository.VehicleRepository;

public class VehicleService {
    private DriverRepository driverRepository;
    private VehicleRepository vehicleRepository;
    public VehicleService() {}
    public VehicleService(DriverRepository driverRepository, VehicleRepository vehicleRepository) {
        this.driverRepository = driverRepository;
        this.vehicleRepository = vehicleRepository;
    }



    public void addVehicleToDriver(Vehicle vehicle , String driverId) {
        for(Driver driver: driverRepository.getDrivers()){
            if(driver.getId().equals(driverId)){
                vehicle.setDriverID(driverId);
                vehicleRepository.addVehicle(vehicle);
                System.out.println("Vehicle added successfully");
            }
        }
    }
    public Vehicle getVehicleByPlate(String plate) {
        for (Vehicle vehicle : vehicleRepository.getVehicles()) {
            if (vehicle.getPlate().equals(plate)) {
                return vehicle;

            }
        }return null;
    }
    public void deleteVehicleByPlate(String plate) {
        for (Vehicle vehicle : vehicleRepository.getVehicles()) {
            if (vehicle.getPlate().equals(plate)) {
                vehicleRepository.removeVehicle(vehicle);
                System.out.println("Vehicle removed successfully");
            }
        }
        System.out.println("Vehicle was not found , could not remove it.");
    }
}

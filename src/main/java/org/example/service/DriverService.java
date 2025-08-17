package org.example.service;

import org.example.model.Driver;
import org.example.model.Vehicle;
import org.example.repository.DriverRepository;
import org.example.repository.VehicleRepository;

import java.util.ArrayList;

public class DriverService {
    private DriverRepository driverRepository;
    private VehicleRepository vehicleRepository;

    public DriverService(DriverRepository driverRepository, VehicleRepository vehicleRepository) {
        this.driverRepository = driverRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public void addDriver(Driver driver) {
        //Regla de no duplicidad
        if (driverRepository.getDrivers().contains(driver)) {
            if(driver.isActive()) {
                System.out.println(driver.getName() + " is already active.");
            }else {
                System.out.println("Driver already exists" + driver.getName()+ "status will be set to active");
                driver.setActive(true);

            }
        } else {
            driverRepository.addDriver(driver);


        }

    }
    public Driver getDriverById(String id) {
        for (Driver driver : driverRepository.getDrivers()) {
            if (driver.getId().equals(id)) {
                return driver;
            }
        }
        return null;
    }
    public ArrayList<Vehicle> getVehiclesByDriverId(String driverId) {
        ArrayList<Vehicle> result = new ArrayList<>();
        for (Vehicle v : vehicleRepository.getVehicles()) {
            if (v.getDriverID() != null && v.getDriverID().equals(driverId)) {
                result.add(v);
            }
        }
        return result;
    }

    public ArrayList<Driver> getDrivers() {
        return driverRepository.getDrivers();
    }
    public void removeDriver(Driver driver) {
        if (driverRepository.getDrivers().contains(driver)) {
            driverRepository.removeDriver(driver);
            System.out.println("Driver removed");
        }
    }
}

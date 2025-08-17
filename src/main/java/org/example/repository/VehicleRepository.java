package org.example.repository;

import org.example.model.Driver;
import org.example.model.Vehicle;
import org.example.service.VehicleService;

import java.util.ArrayList;

public class VehicleRepository {
    private ArrayList<Vehicle> vehicles=new ArrayList<>();
    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }


    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);



    }
    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

}

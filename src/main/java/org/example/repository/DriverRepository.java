package org.example.repository;

import org.example.model.Driver;

import java.util.ArrayList;

public class DriverRepository {
    private ArrayList<Driver> drivers= new ArrayList<>();

    public ArrayList<Driver> getDrivers() {
        return drivers;
    }
    public void addDriver(Driver driver) {
        drivers.add(driver);
    }
    public void removeDriver(Driver driver) {
        driver.setActive(false);
    }
}

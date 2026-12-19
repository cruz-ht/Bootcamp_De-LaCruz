package com.example.dealershipapi.services;

import com.example.dealershipapi.entities.Vehicle;
import com.example.dealershipapi.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VehiclesService {

    @Autowired
    VehicleRepository vehicleRepository;

    public List<Vehicle> getAllVehicles(){
        List<Vehicle> vehicles = vehicleRepository.findAll();

        return vehicles;
    }

    //SEARCH WITH OPTIONAL FILTERS
    public List<Vehicle> searchVehicles(BigDecimal minPrice, BigDecimal maxPrice, String make, String model, Integer minYear, Integer maxYear, String color, Integer minMiles, Integer maxMiles, String type) {

        List<Vehicle> results = new ArrayList<>();

        for (Vehicle vehicle : vehicleRepository.findAll()) {

            if (minPrice != null && vehicle.getPrice().compareTo(minPrice) < 0) continue;
            if (maxPrice != null && vehicle.getPrice().compareTo(maxPrice) > 0) continue;

            //MAKE / MODEL
            if (make != null && !vehicle.getMake().equalsIgnoreCase(make)) continue;
            if (model != null && !vehicle.getModel().equalsIgnoreCase(model)) continue;


            if (minYear != null && vehicle.getYear() < minYear) continue;
            if (maxYear != null && vehicle.getYear() > maxYear) continue;

            if (color != null && !vehicle.getColor().equalsIgnoreCase(color)) continue;

            if (minMiles != null && vehicle.getOdometer() < minMiles) continue;
            if (maxMiles != null && vehicle.getOdometer() > maxMiles) continue;

            if (type != null && !vehicle.getVehicleType().equalsIgnoreCase(type)) continue;

            //passed every filter that was used
            results.add(vehicle);
        }
        return results;
    }


    public Optional<Vehicle> getVehicleById(Long id){
        var vehicle = vehicleRepository.findById(id);

        return vehicle;
    }

    public boolean delete(Long id){

        var vehicleToDelete = vehicleRepository.findById(id);
        if(vehicleToDelete.isEmpty()){
            return false;
        }

        vehicleRepository.delete(vehicleToDelete.get());
        return true;
    }

    public Vehicle create (Vehicle vehicle) {
        Vehicle newVehicle = vehicleRepository.save(vehicle);

        return newVehicle;
    }

    public Vehicle update(Long id, Vehicle vehicle) {
        Optional<Vehicle> updateVehicle = vehicleRepository.findById(id);

        if (updateVehicle.isEmpty()) {
            return null;
        }


        Vehicle vehicleToUpdate = updateVehicle.get();

        vehicleToUpdate.setVin(vehicle.getVin());
        vehicleToUpdate.setYear(vehicle.getYear());
        vehicleToUpdate.setMake(vehicle.getMake());
        vehicleToUpdate.setModel(vehicle.getModel());
        vehicleToUpdate.setVehicleType(vehicle.getVehicleType());
        vehicleToUpdate.setColor(vehicle.getColor());
        vehicleToUpdate.setOdometer(vehicle.getOdometer());
        vehicleToUpdate.setPrice(vehicle.getPrice());

        vehicleRepository.save(vehicleToUpdate);
        return vehicleToUpdate;
    }
}
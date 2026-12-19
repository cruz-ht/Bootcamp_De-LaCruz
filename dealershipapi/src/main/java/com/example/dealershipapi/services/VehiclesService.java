package com.example.dealershipapi.services;

import com.example.dealershipapi.entities.Vehicle;
import com.example.dealershipapi.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    public Optional<Vehicle> getVehiclesById(Long id){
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

        //pull the vehicle out of the Optional,
        //so JPA knows which row to update
        Vehicle vehicleToUpdate = updateVehicle.get();

        //copy the new information onto the existing vehicle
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

package com.example.dealershipapi.repositories;

import com.example.dealershipapi.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
//table we're working with and the type for prim key
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}

package com.example.dealershipapi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Vehicle {

    @Id //primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "VIN is required")
    @Column(nullable = false, unique = true)
    private Integer vin;

    @NotNull(message = "Year is required")
    private Integer year;

    @NotBlank(message = "Make is required")
    @Column(nullable = false, length = 50)
    private String make;

    @NotBlank(message = "Model is required")
    @Column(nullable = false, length = 50)
    private String model;

    @NotBlank(message = "Vehicle type is required")
    @Column(nullable = false, length = 30)
    private String vehicleType;

    @NotBlank(message = "Color is required")
    @Column(nullable = false, length = 30)
    private String color;

    @NotNull(message = "Odometer is required")
    @PositiveOrZero(message = "Odometer cannot be negative")
    private Integer odometer;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

}

package com.vidhu.car_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Car {

    @Id
    private String chassisNumber;
    private String make;
    private String model;
    private LocalDate dateOfManufacture;
    @Column(nullable = true)
    private LocalDate dateOfPurchase;
    @Column(nullable = true)
    private int userId;


    public Car(String chassisNumber, String make, String model, LocalDate dateOfManufacture) {
        this.chassisNumber=chassisNumber;
        this.dateOfManufacture =dateOfManufacture;
        this.make=make;
        this.model=model;
    }
}

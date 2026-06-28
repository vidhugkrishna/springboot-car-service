package com.vidhu.car_service.dto;


import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarModel {

    private String chassisNumber;
    private String make;
    private String model;
    private LocalDate dateOfManufacture;
    private LocalDate dateOfPurchase ;
    private Integer userId;
}

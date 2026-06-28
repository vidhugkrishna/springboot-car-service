package com.vidhu.car_service.dto;

import com.vidhu.car_service.model.Car;
import lombok.Data;

@Data
public class CarStockResponse {
    private boolean stockAvailable;
    private String message;
    private String availableChassisNumber;
}

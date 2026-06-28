package com.vidhu.car_service.controller;

import com.vidhu.car_service.dto.CarModel;
import com.vidhu.car_service.dto.CarStockResponse;
import com.vidhu.car_service.model.Car;
import com.vidhu.car_service.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("car")
public class CarController {

    @Autowired
    CarService carService;

    @GetMapping("getAllCars")
    public ResponseEntity<List<Car>> getAllCars(){
        return carService.getAllCars();
    }

    @PostMapping("carMade")
    public ResponseEntity<String> carMade(@RequestBody CarModel carModel){
        System.out.println(carModel);
        return carService.carManufactured(carModel);
    }

    @GetMapping("carPurchase/{make}/{model}")
    public ResponseEntity<CarStockResponse> carPurchase(@RequestParam int userId, @PathVariable String make, @PathVariable String model){
        return carService.carPurchase(userId, make, model);
    }


}

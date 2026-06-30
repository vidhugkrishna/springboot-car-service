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

    @GetMapping("all")
    public ResponseEntity<List<Car>> getAllCars(){
        return carService.getAllCars();
    }

    @PostMapping("add")
    public ResponseEntity<String> carMade(@RequestBody CarModel carModel){
        return carService.carManufactured(carModel);
    }

    @GetMapping("{userId}")
    public ResponseEntity<List<Car>> getCars(@PathVariable int userId){
        return carService.getUsersAllCar(userId);
    }



    @GetMapping("stockCheck/{make}/{model}")
    public ResponseEntity<CarStockResponse> stockCheck(@RequestParam int userId, @PathVariable String make, @PathVariable String model){
        return carService.carStockCheck(userId, make, model);
    }

    @PutMapping("purchase")
    public ResponseEntity<?> carPurchase(@RequestParam int userId, @RequestParam String chaseNumber){
        return carService.carPurchase(userId,chaseNumber);
    }


}

package com.vidhu.car_service.service;

import com.vidhu.car_service.dto.CarModel;
import com.vidhu.car_service.dto.CarStockResponse;
import com.vidhu.car_service.model.Car;
import com.vidhu.car_service.repo.CarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    @Autowired
    CarRepo carRepo;


    public ResponseEntity<List<Car>> getAllCars() {
        List<Car> cars = carRepo.findAll();
        if (cars.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(cars);
    }

    public ResponseEntity<String> carManufactured(CarModel carModel) {
        if(carRepo.existsById(carModel.getChassisNumber())){
            return new ResponseEntity<>("Car details already added", HttpStatus.CONFLICT);
        }else{
            Car carObject = new Car(carModel.getChassisNumber(),carModel.getMake(),carModel.getModel(),carModel.getDateOfManufacture());
            carRepo.save(carObject);
            return new ResponseEntity<>(carModel.getModel()+" chassic: "+carModel.getChassisNumber()+" added ", HttpStatus.OK);
        }
    }

    public ResponseEntity<CarStockResponse> carStockCheck(int userId, String make, String model) {
        Optional<Car> car = carRepo.findFirstByMakeAndModel(make,model);
        CarStockResponse carResponse = new CarStockResponse();
        if(car.isEmpty()){
            carResponse.setStockAvailable(false);
            carResponse.setAvailableChassisNumber("");
            carResponse.setMessage("Not stock available for "+ make+" "+model);
            return new ResponseEntity(carResponse,HttpStatus.NO_CONTENT);
        }else{
            carResponse.setStockAvailable(true);
            carResponse.setAvailableChassisNumber(car.get().getChassisNumber());
            carResponse.setMessage("Stock available for "+ make+" "+model);
            return new ResponseEntity(carResponse,HttpStatus.OK);
        }
    }

    public ResponseEntity<?> carPurchase(int userId, String chaseNumber) {
        if (carRepo.existsById(chaseNumber)) {
            Car car = carRepo.findById(chaseNumber).get();
            if (car.getDateOfPurchase() != null) {
                return new ResponseEntity<>("This specific car is sold out", HttpStatus.NO_CONTENT);
            }
            car.setDateOfPurchase(LocalDate.now());
            car.setUserId(userId);
            Car savedCar = carRepo.save(car);
            return new ResponseEntity<>(savedCar, HttpStatus.OK);

        }
        return new ResponseEntity<>("This specific car is not for sale", HttpStatus.NO_CONTENT);
    }

    public ResponseEntity<List<Car>> getUsersAllCar(int userId) {
        List<Car> cars = carRepo.findByuserId(userId);
        return new ResponseEntity<>(cars,HttpStatus.OK);
    }
}

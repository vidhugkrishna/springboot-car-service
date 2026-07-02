package com.vidhu.car_service.repo;

import com.vidhu.car_service.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CarRepo extends JpaRepository<Car,String> {

    Optional<Car> findFirstByMakeAndModel(String make, String model);

    List<Car> findByuserId(int userId);
}

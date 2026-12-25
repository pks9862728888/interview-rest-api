package com.demo.interviewrestapi.controller;

import com.demo.interviewrestapi.exchange.request.CarFilter;
import com.demo.interviewrestapi.exchange.response.CarListResponse;
import com.demo.interviewrestapi.exchange.response.CarResponse;
import com.demo.interviewrestapi.model.Car;
import com.demo.interviewrestapi.repository.CarRepositoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/crud")
@RequiredArgsConstructor
public class CrudController {
    private final CarRepositoryService carRepositoryService;

    @GetMapping("/find-car")
    public ResponseEntity<CarResponse> findCars(@RequestBody CarFilter carFilter) {
        log.info("Finding cars by filter: {}", carFilter);
        CarResponse carResponse = carRepositoryService.findCars(carFilter);
        log.info("Car response: {}", carResponse);
        return carResponse != null ? ResponseEntity.ok(carResponse) : ResponseEntity.notFound().build();
    }

    @GetMapping("/find-cars")
    public  ResponseEntity<CarListResponse> findCars(@RequestParam Long pageNumber, @RequestParam Long pageSize) {
        log.info("Finding all cars for page: {}, pageSize: {}", pageNumber, pageSize);
        return ResponseEntity.ok(carRepositoryService.findAllCars(pageNumber, pageSize));
    }

    @PostMapping("/add-car")
    public ResponseEntity<CarResponse> addCar(@RequestBody Car car) {
        log.info("Adding car: {}", car);
        CarResponse carResponse = carRepositoryService.addCar(car);
        log.info("Car added: {}", carResponse);
        return new ResponseEntity<>(carResponse, HttpStatus.CREATED);
    }

    @DeleteMapping("/remove-car")
    public ResponseEntity<CarResponse> removeCar(@RequestBody Car car) {
        log.info("Removing car: {}", car);
        carRepositoryService.removeCar(car);
        return ResponseEntity.noContent().build();
    }
}

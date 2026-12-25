package com.demo.interviewrestapi.repository;

import com.demo.interviewrestapi.exchange.request.CarFilter;
import com.demo.interviewrestapi.exchange.response.CarListResponse;
import com.demo.interviewrestapi.exchange.response.CarResponse;
import com.demo.interviewrestapi.model.Car;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class CarRepositoryService {

    private static final Map<String, CarResponse> carResponseMap = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        carResponseMap.put("Toyota#Camry", new CarResponse(new Car("Toyota", "Camry")));
        carResponseMap.put("Honda#Civic", new CarResponse(new Car("Honda", "Civic")));
        carResponseMap.put("Ford#Mustang", new CarResponse(new Car("Ford", "Mustang")));
    }

    public CarResponse findCars(CarFilter carFilter) {
        String key = carFilter.getKey();
        return carResponseMap.get(key);
    }

    public CarListResponse findAllCars(Long pageNumber, Long pageSize) {
        CarListResponse clr = new CarListResponse(new ArrayList<>(carResponseMap.values()
                .stream()
                .map(CarResponse::getData)
                .skip((pageNumber - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList())));
        clr.setCurrentPage(pageNumber);
        clr.setPageSize(pageSize);
        clr.setTotalPages(carResponseMap.size() / pageSize + (carResponseMap.size() % pageSize == 0 ? 0 : 1));
        return clr;
    }

    public CarResponse addCar(Car car) {
        String key = car.getName() + "#" + car.getModel();
        carResponseMap.put(key, new CarResponse(car));
        return carResponseMap.get(key);
    }

    public void removeCar(Car car) {
        String key = car.getName() + "#" + car.getModel();
        carResponseMap.remove(key);
    }
}

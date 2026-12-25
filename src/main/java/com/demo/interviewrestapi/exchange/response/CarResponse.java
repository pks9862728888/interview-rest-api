package com.demo.interviewrestapi.exchange.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class CarResponse extends RestResponse<CarResponse.Car> {

    public CarResponse(CarResponse.Car data) {
        super(data);
    }

    @Getter
    @Setter
    @ToString
    @AllArgsConstructor
    public static class Car {
        private String name;
        private String model;
    }
}

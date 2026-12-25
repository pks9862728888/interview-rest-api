package com.demo.interviewrestapi.exchange.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class CarListResponse extends RestResponse<List<CarResponse.Car>> {

    public CarListResponse(List<CarResponse.Car> data) {
        super(data);
    }
}

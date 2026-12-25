package com.demo.interviewrestapi.exchange.response;

import com.demo.interviewrestapi.model.Car;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class CarListResponse extends RestResponse<List<Car>> {

    public CarListResponse(List<Car> data) {
        super(data);
    }
}

package com.demo.interviewrestapi.exchange.response;

import com.demo.interviewrestapi.model.Car;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class CarResponse extends RestResponse<Car> {

    public CarResponse(Car data) {
        super(data);
    }
}

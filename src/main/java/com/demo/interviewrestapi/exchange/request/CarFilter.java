package com.demo.interviewrestapi.exchange.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class CarFilter {
    private String name;
    private String model;

    public String getKey() {
        return getName() + "#" + getModel();
    }
}

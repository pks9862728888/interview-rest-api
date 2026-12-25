package com.demo.interviewrestapi.resquestparsing.exchange;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class CarResponseData {

    @JsonAlias("name")
    private String name;
    private String model;
}

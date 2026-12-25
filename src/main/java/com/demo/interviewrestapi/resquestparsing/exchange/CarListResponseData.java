package com.demo.interviewrestapi.resquestparsing.exchange;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class CarListResponseData {
    @JsonAlias("data")
    private List<CarResponseData> cars;
    private long currentPage;
    private long pageSize;
    private long totalPages;
}

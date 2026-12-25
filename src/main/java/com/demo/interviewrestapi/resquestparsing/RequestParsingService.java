package com.demo.interviewrestapi.resquestparsing;

import com.demo.interviewrestapi.exchange.request.CarFilter;
import com.demo.interviewrestapi.resquestparsing.exchange.CarListResponseData;
import com.demo.interviewrestapi.resquestparsing.exchange.CarResponseData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.net.*;
import java.net.http.*;

@Slf4j
@Service
public class RequestParsingService {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newHttpClient();

    private static final String BASE_URL = "http://localhost:8080/api/crud";

    @EventListener(ApplicationReadyEvent.class)
    public void execute() {
        findCar();
        findCars();
        deleteCar();
    }

    public void findCar() {
        try {
            CarFilter carFilter = new CarFilter("Ford", "Mustang");
            String requestBody = objectMapper.writeValueAsString(carFilter);

            HttpRequest httpRequest = HttpRequest.newBuilder(
                    URI.create(BASE_URL + "/find-car"))
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .method("GET",
                            HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();
            HttpResponse<String> httpResponse = httpClient.send(
                    httpRequest, HttpResponse.BodyHandlers.ofString());
            if (httpResponse.statusCode() == 200) {
                JsonNode dataJsonNode = objectMapper.readTree(httpResponse.body()).get("data");
                CarResponseData carResponse = objectMapper.treeToValue(
                        dataJsonNode, CarResponseData.class);
                log.info("Got carResponse: {}", carResponse);
            }
        } catch (Exception e) {
            log.error("Error occurred while fetching car data: {}", e.toString());
            throw new RuntimeException(e);
        }
    }

    public void findCars() {
        try {
            int currentPage = 1;
            int pageSize = 2;
            boolean hasNextPage = true;
            while (hasNextPage) {
                HttpRequest httpRequest = HttpRequest.newBuilder(
                                URI.create(BASE_URL + "/find-cars?pageNumber=%d&pageSize=%d"
                                        .formatted(currentPage, pageSize)))
                        .header("Accept", "application/json")
                        .GET()
                        .build();
                HttpResponse<String> httpResponse = httpClient.send(
                        httpRequest, HttpResponse.BodyHandlers.ofString());
                if (httpResponse.statusCode() == 200) {
                    CarListResponseData carListResponse = objectMapper.readValue(
                            httpResponse.body(), CarListResponseData.class);
                    log.info("Got carListResponse: {}", carListResponse);
                    hasNextPage = carListResponse.getCurrentPage() < carListResponse.getTotalPages();
                    currentPage++;
                } else {
                    throw new IllegalStateException("Unexpected response status: " + httpResponse.statusCode());
                }
            }
        } catch (Exception e) {
            log.error("Error occurred while fetching car list data: {}", e.toString());
            throw new RuntimeException(e);
        }
    }

    public void deleteCar() {
        try {
            CarFilter carFilter = new CarFilter("Ford", "Mustang");
            String requestBody = objectMapper.writeValueAsString(carFilter);

            HttpRequest httpRequest = HttpRequest.newBuilder(
                            URI.create(BASE_URL + "/remove-car"))
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .method("DELETE", HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();
            HttpResponse<String> httpResponse = httpClient.send(
                    httpRequest, HttpResponse.BodyHandlers.ofString());
            if (httpResponse.statusCode() == 204) {
                log.info("Car deleted");
            }
        } catch (Exception e) {
            log.error("Error occurred while deleting car: {}", e.toString());
            throw new RuntimeException(e);
        }
    }
}

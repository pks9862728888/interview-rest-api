package com.demo.interviewrestapi.controller;

import com.demo.interviewrestapi.exchange.request.CarFilter;
import com.demo.interviewrestapi.exchange.response.CarListResponse;
import com.demo.interviewrestapi.exchange.response.CarResponse;
import com.demo.interviewrestapi.model.Car;
import com.demo.interviewrestapi.repository.CarRepositoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CrudController.class)
class CrudControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CarRepositoryService carRepositoryService;

    @Test
    void testFindCarSuccess() throws Exception {
        when(carRepositoryService.findCars(argThat(filter ->
                filter != null &&
                        "Toyota".equals(filter.getName())
                        && "Camry".equals(filter.getModel()))))
                .thenReturn(new CarResponse(new Car("Toyota", "Camry")));

        mockMvc.perform(get("/api/crud/find-car")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"Toyota\", \"model\": \"Camry\"}"))
                .andExpectAll(
                        status().isOk(),
                        content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON),
                        jsonPath("$.data.name").value("Toyota"),
                        jsonPath("$.data.model").value("Camry")
                );
    }

    @Test
    void testFindCarFailure() throws Exception {
        when(carRepositoryService.findCars(any(CarFilter.class)))
                .thenReturn(null);

        mockMvc.perform(get("/api/crud/find-car")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"Toyota\", \"model\": \"Camry\"}"))
                .andExpectAll(
                        status().isNotFound(),
                        jsonPath("$.data").doesNotExist()
                );
    }

    @Test
    void testFindCarsSuccess() throws Exception {
        when(carRepositoryService.findAllCars(1L, 2L))
                .thenReturn(new CarListResponse(List.of(
                        new Car("Toyota", "Camry"),
                        new Car("Honda", "Civic")
                )));

        mockMvc.perform(get("/api/crud/find-cars")
                        .queryParam("pageNumber", "1")
                        .queryParam("pageSize", "2"))
                .andExpectAll(
                        status().isOk(),
                        content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON),
                        jsonPath("$.data").isArray(),
                        jsonPath("$.data[0].name").value("Toyota"),
                        jsonPath("$.data[0].model").value("Camry"),
                        jsonPath("$.data[1].name").value("Honda"),
                        jsonPath("$.data[1].model").value("Civic")
                );
    }

    @Test
    void addCar() throws Exception {
        when(carRepositoryService.addCar(argThat(car ->
                car != null &&
                        "Toyota".equals(car.getName()) &&
                        "BMW".equals(car.getModel()))))
                .thenReturn(new CarResponse(new Car("Toyota", "BMW")));
        mockMvc.perform(post("/api/crud/add-car")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"Toyota\", \"model\": \"BMW\"}"))
                .andExpectAll(
                        status().isCreated(),
                        content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON),
                        jsonPath("$.data.name").value("Toyota"),
                        jsonPath("$.data.model").value("BMW")
                );
    }

    @Test
    void removeCarSuccess() throws Exception {
        doNothing()
                .when(carRepositoryService)
                .removeCar(argThat(car ->
                        car != null &&
                                "Toyota".equals(car.getName()) &&
                                "Camry".equals(car.getModel())));
        mockMvc.perform(delete("/api/crud/remove-car")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"Toyota\", \"model\": \"Camry\"}"))
                .andExpectAll(
                        status().isNoContent()
                );
    }
}

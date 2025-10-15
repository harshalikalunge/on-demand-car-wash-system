package com.example.car_service;

import com.example.car_service.controller.CarController;
import com.example.car_service.dto.CarDto;
import com.example.car_service.service.CarService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.util.Collections;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@ExtendWith(MockitoExtension.class)
class CarControllerTest {
    @InjectMocks
    private CarController carController;

    @Mock
    private CarService carService;

    @Test
    void shouldReturnListOfCarsByUserId() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(carController).build();
        CarDto car = new CarDto();
        car.setId(1L);
        car.setModel("TestModel");
        when(carService.getCarsByUserId(1L)).thenReturn(Collections.singletonList(car));
        mockMvc.perform(get("/cars/user/1").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].model").value("TestModel"));
    }
}

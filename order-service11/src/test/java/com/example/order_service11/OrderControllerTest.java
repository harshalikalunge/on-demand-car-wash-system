package com.example.order_service11;

import com.example.order_service11.controller.OrderController;
import com.example.order_service11.dto.OrderDto;
import com.example.order_service11.service.OrderService;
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
class OrderControllerTest {
    @InjectMocks
    private OrderController orderController;

    @Mock
    private OrderService orderService;

    private MockMvc mockMvc;

    @Test
    void shouldReturnListOfOrdersByUser() throws Exception {
        mockMvc = MockMvcBuilders.standaloneSetup(orderController).build();
        OrderDto order = new OrderDto();
        order.setId(1L);
        order.setStatus("NEW");
        when(orderService.getOrdersByUser(1L)).thenReturn(Collections.singletonList(order));
        mockMvc.perform(get("/orders/user/1").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("NEW"));
    }
}

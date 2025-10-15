package com.example.payment_service;

import com.example.payment_service.controller.PaymentController;
import com.example.payment_service.entity.Payment;
import com.example.payment_service.service.PaymentService;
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
class PaymentControllerTest {
    @InjectMocks
    private PaymentController paymentController;

    @Mock
    private PaymentService paymentService;

    private MockMvc mockMvc;

    @Test
    void shouldReturnListOfPayments() throws Exception {
        mockMvc = MockMvcBuilders.standaloneSetup(paymentController).build();
        Payment payment = new Payment();
        payment.setId(1L);
        payment.setAmount(100.0);
        when(paymentService.getAllPayments()).thenReturn(Collections.singletonList(payment));
        mockMvc.perform(get("/payments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].amount").value(100.0));
    }

    @Test
    void shouldReturnReceiptForOrder() throws Exception {
        mockMvc = MockMvcBuilders.standaloneSetup(paymentController).build();
        Payment payment = new Payment();
        payment.setOrderId(1L);
        payment.setAmount(299.0);
        payment.setStatus("SUCCESS");
        when(paymentService.getReceipt(1L)).thenReturn(payment);
        mockMvc.perform(get("/payments/receipts/1").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.amount").value(299.0))
                .andExpect(jsonPath("$.status").value("SUCCESS"));
    }
}

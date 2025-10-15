package com.example.washerservice;

import com.example.washerservice.controller.WasherController;
import com.example.washerservice.entity.Washer;
import com.example.washerservice.service.WasherService;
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
class WasherControllerTest {
    @InjectMocks
    private WasherController washerController;

    @Mock
    private WasherService washerService;

    @Test
    void shouldReturnListOfAvailableWashers() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(washerController).build();
        Washer washer = new Washer();
        washer.setId(1L);
        washer.setName("TestWasher");
        when(washerService.getAvailableWashers()).thenReturn(Collections.singletonList(washer));
        mockMvc.perform(get("/washers/available").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("TestWasher"));
    }
}

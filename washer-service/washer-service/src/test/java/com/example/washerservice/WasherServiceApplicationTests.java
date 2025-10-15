package com.example.washerservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class WasherServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import com.example.washerservice.controller.WasherController;
import com.example.washerservice.service.WasherService;
import com.example.washerservice.entity.Washer;
import java.util.Collections;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(WasherController.class)
class WasherControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WasherService washerService;

    @Test
    void shouldReturnListOfWashers() throws Exception {
        Washer washer = new Washer();
        washer.setId(1L);
        washer.setName("TestWasher");
        when(washerService.getAllWashers()).thenReturn(Collections.singletonList(washer));
        mockMvc.perform(get("/washers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("TestWasher"));
    }
}

package com.example.washerservice;

import com.example.washerservice.entity.Washer;
import com.example.washerservice.repository.WasherRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class WasherServiceApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private WasherRepository washerRepository;

	private Washer washer;

	@BeforeEach
	void setUp() {
		washer = new Washer();
		washer.setId(1L);
		washer.setName("John");
		washer.setLocation("Downtown");
		washer.setRating(4.5);
	}

	@Test
	void testCreateWasher() throws Exception {
		when(washerRepository.save(any(Washer.class))).thenReturn(washer);

		mockMvc.perform(post("/washers")
						.contentType("application/json")
						.content("{\"name\": \"John\", \"location\": \"Downtown\", \"rating\": 4.5}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("John"))
				.andExpect(jsonPath("$.location").value("Downtown"))
				.andExpect(jsonPath("$.rating").value(4.5));
	}

	@Test
	void testGetWasherById() throws Exception {
		when(washerRepository.findById(1L)).thenReturn(Optional.of(washer));

		mockMvc.perform(get("/washers/{id}", 1L))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name").value("John"))
				.andExpect(jsonPath("$.location").value("Downtown"))
				.andExpect(jsonPath("$.rating").value(4.5));
	}

	@Test
	void testGetAllWashers() throws Exception {
		when(washerRepository.findAll()).thenReturn(List.of(washer));

		mockMvc.perform(get("/washers"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].name").value("John"))
				.andExpect(jsonPath("$[0].location").value("Downtown"))
				.andExpect(jsonPath("$[0].rating").value(4.5));
	}

	@Test
	void testDeleteWasher() throws Exception {
		when(washerRepository.existsById(1L)).thenReturn(true);

		mockMvc.perform(delete("/washers/{id}", 1L))
				.andExpect(status().isNoContent());

		verify(washerRepository, times(1)).deleteById(1L);
	}
}

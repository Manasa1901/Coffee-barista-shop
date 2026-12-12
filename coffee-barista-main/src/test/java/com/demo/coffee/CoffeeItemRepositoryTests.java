package com.demo.coffee;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@SpringBootTest
class CoffeeItemRepositoryTests {

    @Autowired
    private CoffeeItemRepository coffeeItemRepository;

    @BeforeEach
    void clearMenu() {
        coffeeItemRepository.deleteAll();
    }

    @Test
    void performsCoffeeCrudThroughRestEndpoints() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(
                new CoffeeItemController(coffeeItemRepository)).build();

        mockMvc.perform(post("/api/coffees")
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Filter Coffee",
                                  "description": "South Indian filter coffee",
                                  "price": 4.50,
                                  "type": "hot",
                                  "mood": "sleepy"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Filter Coffee"));

        long id = coffeeItemRepository.findAll().getFirst().getId();

        mockMvc.perform(get("/api/coffees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Filter Coffee"));

        mockMvc.perform(get("/api/coffees/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("hot"));

        mockMvc.perform(put("/api/coffees/{id}", id)
                        .contentType(APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Iced Filter Coffee",
                                  "description": "Chilled South Indian filter coffee",
                                  "price": 5.00,
                                  "type": "cold",
                                  "mood": "sleepy"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Iced Filter Coffee"));

        MockMvc recommendationMvc = MockMvcBuilders.standaloneSetup(
                        new CoffeeController(new CoffeeRecommendationService(coffeeItemRepository)))
                .setControllerAdvice(new ApiExceptionHandler())
                .build();

        recommendationMvc.perform(get("/coffee")
                        .param("mood", "sleepy")
                        .param("temperature", "cold"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Iced Filter Coffee"))
                .andExpect(jsonPath("$.price").value(5.00))
                .andExpect(jsonPath("$.reason").isNotEmpty());

        recommendationMvc.perform(get("/coffee")
                        .param("mood", "unknown")
                        .param("temperature", "cold"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").isNotEmpty());

        recommendationMvc.perform(get("/coffee")
                        .param("mood", "happy")
                        .param("temperature", "cold"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").isNotEmpty());

        recommendationMvc.perform(get("/coffee")
                        .param("mood", "sleepy")
                        .param("temperature", "warm"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").isNotEmpty());

        assertThat(coffeeItemRepository.findById(id))
                .get()
                .extracting(CoffeeItem::getPrice)
                .isEqualTo(new java.math.BigDecimal("5.00"));

        mockMvc.perform(delete("/api/coffees/{id}", id))
                .andExpect(status().isNoContent());
        assertThat(coffeeItemRepository.findById(id)).isEmpty();
    }
}

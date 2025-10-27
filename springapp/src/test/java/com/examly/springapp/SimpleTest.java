package com.examly.springapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@ActiveProfiles("test")
@SpringBootTest(classes = SpringappApplication.class)
@AutoConfigureMockMvc
class SimpleTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testAddShowWithoutJWT() throws Exception {
        String showData = """
                {
                    "title": "Test Show",
                    "genre": "Action",
                    "releaseYear": 2025,
                    "rating": 9,
                    "duration": 120
                }
                """;

        mockMvc.perform(MockMvcRequestBuilders.post("/api/shows/addShow")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(showData)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();
    }
}
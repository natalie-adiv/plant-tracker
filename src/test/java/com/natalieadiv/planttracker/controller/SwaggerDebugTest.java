package com.natalieadiv.planttracker.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class SwaggerDebugTest {

    @Autowired
    private MockMvc mockMvc; // This acts as an internal Postman

    @Test
    public void debugSwaggerDefinition() throws Exception {
        // We call the URL that Swagger UI uses to load the API definition.
        // If there's a version conflict, this test will fail and show the exact cause.
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk());
    }
}
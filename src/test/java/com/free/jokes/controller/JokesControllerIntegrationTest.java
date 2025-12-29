package com.free.jokes.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.client.RestTemplate;

import java.net.URI;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class JokesControllerIntegrationTest {


    private JokesController jokesController;
    private RestTemplate restTemplate;
    private static final String mockResponse="Jokes Jokes Jokes";
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        restTemplate= mock(RestTemplate.class);
        jokesController = new JokesController(restTemplate);

        ReflectionTestUtils.setField(jokesController,"jokeAPIURL", "https://demo-api/joke/");
        ReflectionTestUtils.setField(jokesController,"dadJokesURL","https://demo-api/dadJokes/");
        ReflectionTestUtils.setField(jokesController,"randomJokesURL","https://demo-api/joke/");

         mockMvc= MockMvcBuilders.standaloneSetup(jokesController).build();

    }

    @Test
    void getJokes() throws Exception {

        when(restTemplate.getForObject(any(URI.class),eq(Object.class))).thenReturn(mockResponse);

        mockMvc.perform(get("/api/jokes/pun"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(mockResponse));
    }


}

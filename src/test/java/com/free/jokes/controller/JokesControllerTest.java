package com.free.jokes.controller;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.Map;

import static javax.security.auth.callback.ConfirmationCallback.OK;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class JokesControllerTest {


    static JokesController jokesController;
    static RestTemplate restTemplate;
    @BeforeAll
    static void init(){

         restTemplate = mock(RestTemplate.class);
        jokesController= new JokesController(restTemplate);

        ReflectionTestUtils.setField(jokesController,"jokeAPIURL", "https://demo-api/joke/");
        ReflectionTestUtils.setField(jokesController,"dadJokesURL","https://demo-api/dadJokes/");
        ReflectionTestUtils.setField(jokesController,"randomJokesURL","https://demo-api/joke/");

    }

    @Test
    public void welcomeMessageNotNullTest(){

        Object body= jokesController.welcomeMessage().getBody();
        Assertions.assertNotNull(body);
    }

    @Test
    public void welcomeMessageBodyCheckTest(){

        ResponseEntity<Map<String,String>> responseEntity= jokesController.welcomeMessage();

        Map<?,?> body= responseEntity.getBody();
        assertEquals(200,responseEntity.getStatusCodeValue());
        assertTrue(body.containsKey("Dad"));
        assertTrue(body.size()>0);
    }

    @Test
    public void getJokesWithFilterTest(){

        Object mockResponse= "Jokes Jokes Jokes";

        //mocked the rest call
        when(restTemplate.getForObject(any(URI.class),eq(Object.class))).thenReturn(mockResponse);
        ResponseEntity<Object> response= jokesController.getJokes("dad");

        assertEquals(200,response.getStatusCodeValue());
        assertEquals(mockResponse,response.getBody());

    }

    @Test
    public void getJokesWithFilterAsRandomTest(){

        Object mockResponse= "Jokes Jokes Jokes";

        //mocked the rest call
        when(restTemplate.getForObject(any(URI.class),eq(Object.class))).thenReturn(mockResponse);
        ResponseEntity<Object> response= jokesController.getJokes("random");

        assertEquals(200,response.getStatusCodeValue());
        assertEquals(mockResponse,response.getBody());

    }

    @Test
    public void getJokesWithFilterAsPunTest(){

        Object mockResponse= "Jokes Jokes Jokes";

        //mocked the rest call
        when(restTemplate.getForObject(any(URI.class),eq(Object.class))).thenReturn(mockResponse);
        ResponseEntity<Object> response= jokesController.getJokes("pun");

        assertEquals(200,response.getStatusCodeValue());
        assertEquals(mockResponse,response.getBody());

    }


}

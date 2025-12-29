package com.free.jokes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;


@RestController
@RequestMapping("/api/jokes")
public class JokesController {

    //@Autowired
    private final RestTemplate restTemplate;

    JokesController(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    @Value("${http.jokeapi.url}")
    private String jokeAPIURL;

    @Value("${http.dadJokes.url}")
    private String dadJokesURL;

    @Value("${http.randomJokes.url}")
    private String randomJokesURL;

    @Value("${http.baseUrl}")
    private String baseURL;


    @GetMapping
    public ResponseEntity<Map<String,String>> welcomeMessage(){

        Map<String,String> jokeMap = new LinkedHashMap<String, String>();


        jokeMap.put("Any",baseURL+"Any");
        jokeMap.put("Random",baseURL+"Random");
        jokeMap.put("Dad",baseURL+"Dad");
        jokeMap.put("Programming",baseURL+"Programming");
        jokeMap.put("Misc",baseURL+"Misc");
        jokeMap.put("Dark",baseURL+"Dark");
        jokeMap.put("Pun",baseURL+"Pun");
        jokeMap.put("Spooky",baseURL+"Spooky");
        jokeMap.put("Christmas",baseURL+"Christmas");

        return new ResponseEntity<>(jokeMap, HttpStatus.OK);
    }

    @GetMapping("/{filter}")
    public ResponseEntity<Object> getJokes(@PathVariable String filter) {

        URI url = null;
        if(filter.equalsIgnoreCase("dad"))
            url= UriComponentsBuilder.fromUriString(dadJokesURL).build().toUri();
        else if(filter.equalsIgnoreCase("random"))
            url= UriComponentsBuilder.fromUriString(randomJokesURL).build().toUri();
        else
            url = UriComponentsBuilder.fromUriString(jokeAPIURL)
                .path(filter)
                .build().toUri();

        Object jokes = restTemplate.getForObject(url,Object.class);

        return new ResponseEntity<>(jokes, HttpStatus.OK);
    }




}

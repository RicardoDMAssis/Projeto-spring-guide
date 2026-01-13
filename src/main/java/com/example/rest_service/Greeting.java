package com.example.rest_service;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Greeting(Long id, String name, Integer age) {

    public Greeting(Long id, String name){
        this(id, name, null);
    }
}

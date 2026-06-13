package com.Ninja.Spring_Security.controller;

import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class helloworld {
    @GetMapping()
    public String getMethodName(HttpServletRequest request) {
        return "Hello World"+request.getSession().getId();
    }
    
}

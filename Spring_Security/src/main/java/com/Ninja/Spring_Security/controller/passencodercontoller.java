package com.Ninja.Spring_Security.controller;

import org.springframework.web.bind.annotation.RestController;

import com.Ninja.Spring_Security.Service.bycryptservice;
import com.Ninja.Spring_Security.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class passencodercontoller {
    
    @Autowired
    private bycryptservice service;

    @PostMapping("register")
    public User postMethodName(@RequestBody User register) {

        return service.encodepassword(register);
        
    }
    
}

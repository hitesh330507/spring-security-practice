package com.Ninja.Spring_Security.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Ninja.Spring_Security.Repository.Userrepo;
import com.Ninja.Spring_Security.model.User;

@Service
public class bycryptservice {

    @Autowired
    private Userrepo repo;
    BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();

    public User encodepassword(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }
}

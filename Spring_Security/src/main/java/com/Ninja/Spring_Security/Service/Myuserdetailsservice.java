package com.Ninja.Spring_Security.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Ninja.Spring_Security.Repository.Userrepo;
import com.Ninja.Spring_Security.model.User;
import com.Ninja.Spring_Security.model.Userprinciple;
@Service
public class Myuserdetailsservice implements UserDetailsService{


    @Autowired
    private Userrepo repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=repo.findByUsername(username);

        if(user==null)
        {
            System.out.println("404 not found");
            throw new UsernameNotFoundException("User 404");
        }
        return new Userprinciple(user);
    }
}

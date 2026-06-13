package com.Ninja.Spring_Security.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ninja.Spring_Security.model.User;

public interface Userrepo extends JpaRepository<User,Integer>{

     User findByUsername(String username);
     
}
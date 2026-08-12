package com.practice.practice_backend.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/api/public/hello")
    public String hello(Authentication authentication){

        Jwt jwt = (Jwt) authentication.getPrincipal();
        String username = jwt.getClaimAsString("preferred_username");
        String email = jwt.getClaimAsString("email");
        System.out.println("Username: " + authentication.getName());
        System.out.println("Authorities: " + authentication.getAuthorities());


        return "Hello " + username + "! Email: " + email;
    }

    @GetMapping("/api/admin")
    public String helloAdmin(){

        return "Hello Admin";
    }

    @GetMapping("/api/user")
    public String helloUser(){
        return "Hello User";
    }
}

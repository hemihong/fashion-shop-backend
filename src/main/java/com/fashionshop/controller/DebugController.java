package com.fashionshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fashionshop.service.AuthUserService;

@RestController
@RequestMapping("/debug")
public class DebugController {

    @Autowired
    private AuthUserService service;

    @PostMapping("/test-register")
    public String testRegister() {
        boolean created = service.register("testuser", "test@fashion.com", "12345");
        return created ? "✅ User inserted successfully" : "⚠️ User already exists";
    }
}



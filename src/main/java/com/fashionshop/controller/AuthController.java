package com.fashionshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fashionshop.service.AuthUserService;

@Controller
public class AuthController {

    @Autowired
    private AuthUserService authUserService;

    @GetMapping("/login")
    public String loginPage() {
        return "pages/auth/login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "pages/auth/register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model) {

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match!");
            return "pages/auth/register";
        }

        boolean registered = authUserService.register(username, email, password);

        if (!registered) {
            model.addAttribute("error", "Username or email already exists!");
            return "pages/auth/register";
        }

        model.addAttribute("success", "Account created successfully! Please login.");
        return "pages/auth/login";
    }
}

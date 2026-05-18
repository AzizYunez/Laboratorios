package com.seguridad.loginseguro.controller;

import com.seguridad.loginseguro.dto.LoginRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @Valid LoginRequest request) {

        return "success";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }
}
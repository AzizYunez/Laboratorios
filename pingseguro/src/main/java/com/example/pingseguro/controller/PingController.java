package com.example.pingseguro.controller;

import com.example.pingseguro.service.PingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PingController {

    private final PingService pingService;

    public PingController(PingService pingService) {
        this.pingService = pingService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/ping")
    public String ping(
            @RequestParam String ip,
            Model model
    ) {

        String resultado = pingService.hacerPing(ip);

        model.addAttribute("resultado", resultado);

        return "index";
    }
}
package com.formulario.controller;

import org.owasp.encoder.Encode;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FormController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    // ==========================
    // FORMULARIO SEGURO
    // ==========================

    @PostMapping("/seguro")
    public String seguro(@RequestParam String mensaje, Model model) {

        String seguro = Encode.forHtml(mensaje);

        model.addAttribute("mensaje", seguro);

        return "seguro";
    }

    // ==========================
    // FORMULARIO VULNERABLE
    // ==========================

    @PostMapping("/vulnerable")
    public String vulnerable(@RequestParam String mensaje, Model model) {

        model.addAttribute("mensaje", mensaje);

        return "vulnerable";
    }
}
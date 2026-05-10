package com.EjecicioHahing;

import com.EjecicioHahing.HashUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HashController {

    @GetMapping("/inseguro")
    public String formInseguro() {
        return "inseguro";
    }

    @PostMapping("/inseguro")
    public String procesarInseguro(
            @RequestParam String texto,
            @RequestParam String tipo,
            Model model) {

        String resultado = HashUtil.hash(texto, tipo);
        model.addAttribute("hash", resultado);

        return "inseguro";
    }
}
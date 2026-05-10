package com.EjecicioHahing;

import com.EjecicioHahing.SecureHashUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SecureController {

    @GetMapping("/seguro")
    public String formSeguro() {
        return "seguro";
    }

    @PostMapping("/seguro")
    public String procesarSeguro(
            @RequestParam String password,
            Model model) {

        String hash = SecureHashUtil.hash(password);
        model.addAttribute("hash", hash);

        return "seguro";
    }
}
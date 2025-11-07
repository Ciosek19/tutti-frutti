package com.springboot_tutti_frutti.springboot_tutti_frutti.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("titulo", "Bienvenido a Tutti Frutti");
        model.addAttribute("mensaje", "¡Comienza a jugar!");
        return "index";
    }
}

package com.springboot_tutti_frutti.springboot_tutti_frutti.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequestMapping("/juego/multijugador")
public class MultijugadorController {

    @GetMapping("/lobby")
    public String lobby(HttpSession session, RedirectAttributes redirectAttributes) {
        return "lobby";
    }
    
}

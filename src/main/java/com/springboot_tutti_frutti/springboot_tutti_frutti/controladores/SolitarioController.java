package com.springboot_tutti_frutti.springboot_tutti_frutti.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base.PartidaUnJugador;
import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.enums.Dificultad;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/juego/solitario")
public class SolitarioController {

    @GetMapping("/dificultad")
    public String dificultad(HttpSession session, RedirectAttributes redirectAttributes) {
        return "dificultad";
    }

    @PostMapping("/partida")
    public String iniciarPartida(@RequestParam Dificultad dificultad,
            HttpSession session) {
        System.out.println("Dificultad: " + dificultad);
        System.out.println("Categorías: " + dificultad.getCategorias());
        System.out.println("Tiempo: " + dificultad.getSegundos());
        return "redirect:/juego/solitario/partida";
    }

}

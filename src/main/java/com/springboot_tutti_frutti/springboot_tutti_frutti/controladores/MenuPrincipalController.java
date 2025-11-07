package com.springboot_tutti_frutti.springboot_tutti_frutti.controladores;

import java.io.Console;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.springboot_tutti_frutti.springboot_tutti_frutti.validadores.Validaciones;

import jakarta.servlet.http.HttpSession;

@Controller
public class MenuPrincipalController {

   @GetMapping("/")
    public String registro() {
        return "registro";
    }

    @PostMapping("/menu")
    public String procesarRegistro(@RequestParam String usuario,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {
        
        String errores = Validaciones.esNombreValido(usuario);
        if (errores != null) {
            redirectAttributes.addFlashAttribute("error", errores);
            return "redirect:/";
        }

        session.setAttribute("usuario", usuario.trim());
        return "redirect:/menu";
    }

    @GetMapping("/menu")
    public String menu() {
        return "menu_principal";
    }

}
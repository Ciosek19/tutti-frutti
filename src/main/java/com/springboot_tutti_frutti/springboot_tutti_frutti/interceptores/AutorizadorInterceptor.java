package com.springboot_tutti_frutti.springboot_tutti_frutti.interceptores;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.springboot_tutti_frutti.springboot_tutti_frutti.validadores.Validaciones;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AutorizadorInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest peticionPagina,
            HttpServletResponse respuesta,
            Object handler) throws Exception {

        String url = peticionPagina.getRequestURI();
        HttpSession sesion = peticionPagina.getSession();

        if (url.equals("/") || 
            (url.equals("/menu") && "POST".equals(peticionPagina.getMethod()))) {
            return true;
        }

        if (!Validaciones.esValida(sesion)) {
            respuesta.sendRedirect("/");
            return false;
        }

        return true;
    }
}
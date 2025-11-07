package com.springboot_tutti_frutti.springboot_tutti_frutti.validadores;

import jakarta.servlet.http.HttpSession;

public final class Validaciones {

    public static String esNombreValido(String nombre) {
        StringBuilder errores = new StringBuilder();
        if (nombre == null) {
            errores.append("El nombre no puede ser nulo. ");
        } else {
            String nombreTrim = nombre.trim();
            if (nombreTrim.isEmpty()) {
                errores.append("El nombre no puede estar vacío. ");
            }
            if (nombreTrim.length() < 3) {
                errores.append("El nombre debe tener al menos 3 caracteres. ");
            }
            if (nombreTrim.length() > 20) {
                errores.append("El nombre no puede tener más de 20 caracteres. ");
            }
        }
        if (errores.length() == 0) {
            return null;
        }
        return errores.toString().trim();
    }

    public static boolean esValida(HttpSession session) {
        if (session.getAttribute("usuario") == null) {
            return false;
        }
        return true;
    }
}

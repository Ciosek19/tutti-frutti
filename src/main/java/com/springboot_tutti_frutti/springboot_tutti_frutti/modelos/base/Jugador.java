package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base;

import java.util.Map;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.enums.Evento;
import com.springboot_tutti_frutti.springboot_tutti_frutti.observer.IObservador;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Jugador implements IObservador{
    private int id;
    @NotBlank
    @Size(min = 3, max = 20, message = "El nombre debe tener entre 3 y 20 caracteres")
    private String nombre;
    private String sessionId;

    public Jugador(int id, String nombre, String sessionId) {
        this.id = id;
        this.nombre = nombre;
        this.sessionId = sessionId;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setId(int id) {
        this.id = id;
    }

    @Override
    public void actualizar(Evento e, Map<String, Object> info) {
    }
}

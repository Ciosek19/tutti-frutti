package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base;

import java.util.List;

import com.springboot_tutti_frutti.springboot_tutti_frutti.observer.IObservador;

public class Lobby {
    private List<Sala> salas;
    private List<IObservador> observadores;
    
    public Lobby() {
    }

    public List<Sala> getSalas() {
        return salas;
    }

    public List<IObservador> getObservadores() {
        return observadores;
    }

    public void agregarSala(Sala sala) {
        throw new UnsupportedOperationException("Unimplemented method 'agregarSala'");
    }

    public void eliminarSala(Sala sala) {
        throw new UnsupportedOperationException("Unimplemented method 'eliminarSala'");
    }

    public void notificarObservadores() {
        throw new UnsupportedOperationException("Unimplemented method 'notificarObservadores'");
    }

    public void removerObservadores() {
        throw new UnsupportedOperationException("Unimplemented method 'removerObservadores'");
    }
}

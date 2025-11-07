package com.springboot_tutti_frutti.springboot_tutti_frutti.observer;

import java.util.Map;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.enums.Evento;

public interface ISujeto {
    void registrarObservador(IObservador o);
    void eliminarObservador(IObservador o);
    void notificarObservadores(Evento e, Map<String, Object> info);
}

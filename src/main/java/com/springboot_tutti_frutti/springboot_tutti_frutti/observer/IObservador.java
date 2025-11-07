package com.springboot_tutti_frutti.springboot_tutti_frutti.observer;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.enums.Evento;

public interface IObservador {
    void actualizar(Evento e, java.util.Map<String, Object> info);
}

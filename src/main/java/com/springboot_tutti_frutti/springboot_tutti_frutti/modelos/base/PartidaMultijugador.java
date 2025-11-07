package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base;

import java.util.List;
import java.util.Map;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.dtos.ValidacionDTO;
import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.enums.Evento;
import com.springboot_tutti_frutti.springboot_tutti_frutti.observer.IObservador;
import com.springboot_tutti_frutti.springboot_tutti_frutti.observer.ISujeto;

public class PartidaMultijugador extends Partida implements ISujeto {
    private List<Jugador> jugadores;
    
    private List<IObservador> observadores;
    
    public PartidaMultijugador(Jugador creador, int duracion, Juez juez, List<String> categorias, String letra, List<Jugador> jugadores) {
        super(creador, duracion, juez, categorias, letra);
        this.jugadores = jugadores;
    }

    @Override
    public void iniciarPartida() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'iniciarPartida'");
    }

    @Override
    public void finalizarPartida() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'finalizarPartida'");
    }

    @Override
    public List<ValidacionDTO> revisarResultados(List<RespuestaJugador> r) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'revisarResultados'");
    }

    @Override
    public void veredicto(List<ValidacionDTO> v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'veredicto'");
    }

    @Override
    public void registrarObservador(IObservador o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'registrarObservador'");
    }

    @Override
    public void eliminarObservador(IObservador o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminarObservador'");
    }

    @Override
    public void notificarObservadores(Evento e, Map<String, Object> info) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObservadores'");
    }

}

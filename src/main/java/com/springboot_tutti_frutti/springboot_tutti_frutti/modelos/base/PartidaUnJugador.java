package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base;

import java.util.List;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.dtos.ValidacionDTO;
import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.enums.Dificultad;

public class PartidaUnJugador extends Partida {
    
    private Dificultad dificultad;

    public PartidaUnJugador(Jugador creador, int duracion, Juez juez, List<String> categorias, String letra, Dificultad dificultad) {
        super(creador, duracion, juez, categorias, letra);
        this.dificultad = dificultad;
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

    public Dificultad getDificultad() {
        return dificultad;
    }

    public void setDificultad(Dificultad dificultad) {
        this.dificultad = dificultad;
    }
}

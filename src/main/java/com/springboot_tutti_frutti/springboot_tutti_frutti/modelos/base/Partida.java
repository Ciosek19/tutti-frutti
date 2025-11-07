package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base;

import java.util.List;
import java.util.Map;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.dtos.ValidacionDTO;

public abstract class Partida {
    protected Jugador creador;
    protected int duracion;
    protected Juez juez;
    protected List<String> categorias;
    protected String letra;

    public Partida(Jugador creador, int duracion, Juez juez, List<String> categorias, String letra) {
        this.creador = creador;
        this.duracion = duracion;
        this.juez = juez;
        this.categorias = categorias;
        this.letra = letra;
    }

    public abstract void iniciarPartida();

    public abstract void finalizarPartida();

    public abstract List<ValidacionDTO> revisarResultados(List<RespuestaJugador> r);

    public abstract void veredicto(List<ValidacionDTO> v);

    private void inicializarTemporizador() {
        throw new UnsupportedOperationException("Unimplemented method 'inicializarTemporizador'");
    }

    private void procesarRespuestas(String jugadorId, Map<String,String> respuestas) {
        throw new UnsupportedOperationException("Unimplemented method 'procesarRespuestas'");
    }

    public Jugador getCreador() {
        return creador;
    }

    public void setCreador(Jugador creador) {
        this.creador = creador;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public Juez getJuez() {
        return juez;
    }

    public void setJuez(Juez juez) {
        this.juez = juez;
    }

    public List<String> getCategorias() {
        return categorias;
    }

    public void setCategorias(List<String> categorias) {
        this.categorias = categorias;
    }

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

}

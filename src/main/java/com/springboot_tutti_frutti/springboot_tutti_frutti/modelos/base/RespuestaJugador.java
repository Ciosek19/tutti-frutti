package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base;

import java.util.Map;

public class RespuestaJugador {
    private Jugador jugador;
    private Map<String, String> respuestas;
    private String letra;

    public RespuestaJugador(Jugador jugador, Map<String, String> respuestas, String letra) {
        this.jugador = jugador;
        this.respuestas = respuestas;
        this.letra = letra;
    }
    public Jugador getJugador() {
        return jugador;
    }
    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }
    public Map<String, String> getRespuestas() {
        return respuestas;
    }
    public void setRespuestas(Map<String, String> respuestas) {
        this.respuestas = respuestas;
    }
    public String getLetra() {
        return letra;
    }
    public void setLetra(String letra) {
        this.letra = letra;
    }
}

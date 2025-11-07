package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.dtos;

import java.util.List;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base.Jugador;

public class ValidacionesDTO {
    private Jugador jugador;
    private List<ValidacionDTO> validaciones;
    private String letra;
    private int puntajeTotal;
    private int respuestasValidas;
    private int respuestasInvalidas;

    public ValidacionesDTO(Jugador jugador, List<ValidacionDTO> validaciones, String letra, int puntajeTotal,
            int respuestasValidas, int respuestasInvalidas) {
        this.jugador = jugador;
        this.validaciones = validaciones;
        this.letra = letra;
        this.puntajeTotal = puntajeTotal;
        this.respuestasValidas = respuestasValidas;
        this.respuestasInvalidas = respuestasInvalidas;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public List<ValidacionDTO> getValidaciones() {
        return validaciones;
    }

    public void setValidaciones(List<ValidacionDTO> validaciones) {
        this.validaciones = validaciones;
    }

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

    public int getPuntajeTotal() {
        return puntajeTotal;
    }

    public void setPuntajeTotal(int puntajeTotal) {
        this.puntajeTotal = puntajeTotal;
    }

    public int getRespuestasValidas() {
        return respuestasValidas;
    }

    public void setRespuestasValidas(int respuestasValidas) {
        this.respuestasValidas = respuestasValidas;
    }

    public int getRespuestasInvalidas() {
        return respuestasInvalidas;
    }

    public void setRespuestasInvalidas(int respuestasInvalidas) {
        this.respuestasInvalidas = respuestasInvalidas;
    }
}

package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base;

import java.util.List;
import java.util.Map;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.enums.EstadoSala;
import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.enums.Evento;
import com.springboot_tutti_frutti.springboot_tutti_frutti.observer.IObservador;
import com.springboot_tutti_frutti.springboot_tutti_frutti.observer.ISujeto;

public class Sala implements IObservador, ISujeto{
    private String codigo;
    private List<Jugador> jugadores;
    private PartidaMultijugador partidaActual;
    private int cantidadCateogorias;
    private int duracion;
    private int maximoJugadores;
    private EstadoSala estado;
    private List<IObservador> observadores;
    
    public Sala(String codigo, int cantidadCateogorias, int duracion, int maximoJugadores) {
        this.codigo = codigo;
        this.cantidadCateogorias = cantidadCateogorias;
        this.duracion = duracion;
        this.maximoJugadores = maximoJugadores;
        this.estado = EstadoSala.ESPERANDO;
    }

    public void agregarJugador(Jugador jugador) {
        throw new UnsupportedOperationException("Unimplemented method 'agregarJugador'");
    }
    public void eliminarJugador(Jugador jugador) {
        throw new UnsupportedOperationException("Unimplemented method 'eliminarJugador'");
    }
    public void notificarObservadores() {
        throw new UnsupportedOperationException("Unimplemented method 'notificarObservadores'");
    }
    public void removerObservadores() {
        throw new UnsupportedOperationException("Unimplemented method 'removerObservadores'");
    }

    public String getCodigo() {
        return codigo;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }
    public PartidaMultijugador getPartidaActual() {
        return partidaActual;
    }
    public int getCantidadCateogorias() {
        return cantidadCateogorias;
    }
    public int getDuracion() {
        return duracion;
    }
    public int getMaximoJugadores() {
        return maximoJugadores;
    }
    public EstadoSala getEstado() {
        return estado;
    }
    public List<IObservador> getObservadores() {
        return observadores;
    }
    
    public void setCantidadCateogorias(int cantidadCateogorias) {
        this.cantidadCateogorias = cantidadCateogorias;
    }
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    public void setMaximoJugadores(int maximoJugadores) {
        this.maximoJugadores = maximoJugadores;
    }
    public void setEstado(EstadoSala estado) {
        this.estado = estado;
    }
    public void setPartidaActual(PartidaMultijugador partidaActual) {
        this.partidaActual = partidaActual;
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

    @Override
    public void actualizar(Evento e, Map<String, Object> info) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }
}

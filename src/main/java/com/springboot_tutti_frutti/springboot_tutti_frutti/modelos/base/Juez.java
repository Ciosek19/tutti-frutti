package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base;

import java.util.List;

import com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.dtos.ValidacionesDTO;
import com.springboot_tutti_frutti.springboot_tutti_frutti.servicios.ServicioIA;

public class Juez {
    private ServicioIA servicioIA;

    public Juez() {
    }

    public Juez(ServicioIA servicioIA) {
        this.servicioIA = servicioIA;
    }

    public ServicioIA getServicioIA() {
        return servicioIA;
    }

    public void asignarCategoriasYLetra(int cantidadCateogorias){
        throw new UnsupportedOperationException("Unimplemented method 'asignarCategoriasYLetra'");
    }

    public List<ValidacionesDTO> revisarResultados(List<RespuestaJugador> respuestas){
        throw new UnsupportedOperationException("Unimplemented method 'revisarResultados'");
    }
}

package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.dtos;

public class ValidacionDTO {
    private String categoria;
    private String respuesta;
    private boolean esValida;
    private int puntos;
    private String razon;

    public ValidacionDTO(String categoria, String respuesta, boolean esValida, int puntos, String razon) {
        this.categoria = categoria;
        this.respuesta = respuesta;
        this.esValida = esValida;
        this.puntos = puntos;
        this.razon = razon;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public boolean isEsValida() {
        return esValida;
    }

    public void setEsValida(boolean esValida) {
        this.esValida = esValida;
    }

    public int getpuntos() {
        return puntos;
    }

    public void setpuntos(int puntos) {
        this.puntos = puntos;
    }

    public String getRazon() {
        return razon;
    }

    public void setRazon(String razon) {
        this.razon = razon;
    }
}

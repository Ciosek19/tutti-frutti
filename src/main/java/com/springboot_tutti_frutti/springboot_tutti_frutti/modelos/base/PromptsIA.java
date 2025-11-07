package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.base;

import java.util.List;

public final class PromptsIA {
    private List<String> categoriasDisponibles;
    private List<String> letrasDisponibles;

    public void cargarCategoriasYLetras() {
        throw new UnsupportedOperationException("Unimplemented method 'cargarCategoriasYLetras'");
    }

    public List<String> getCategoriasDisponibles() {
        return categoriasDisponibles;
    }

    public List<String> getLetrasDisponibles() {
        return letrasDisponibles;
    }

    public String getPromptCategoriasYLetra(int cantidadCateogorias) {
        throw new UnsupportedOperationException("Unimplemented method 'getPromptCategoriasYLetra'");
    }

    public String getPromptRevisarResultadoUnJugador() {
        throw new UnsupportedOperationException("Unimplemented method 'getPromptRevisarResultadoUnJugador'");
    }

    public String getPromptRevisarResultadoMultijugador() {
        throw new UnsupportedOperationException("Unimplemented method 'getPromptRevisarResultadoMultijugador'");
    }
}

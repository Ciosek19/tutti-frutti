package com.springboot_tutti_frutti.springboot_tutti_frutti.modelos.enums;

public enum Dificultad {
    FACIL(8, 120),
    MEDIO(10, 180),
    DIFICIL(12, 300);

    private final int categorias;
    private final int segundos;

    Dificultad(int categorias, int segundos) {
        this.categorias = categorias;
        this.segundos = segundos;
    }

    public int getCategorias() { return categorias; }
    public int getSegundos() { return segundos; }
}

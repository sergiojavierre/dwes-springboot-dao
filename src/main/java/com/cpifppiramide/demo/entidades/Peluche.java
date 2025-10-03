package com.cpifppiramide.demo.entidades;

public class Peluche {

    private final String nombre;

    public Peluche(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Peluche{" +
                "nombre='" + nombre + '\'' +
                '}';
    }
}

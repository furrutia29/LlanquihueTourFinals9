package model;

import utils.Registrable;

/**
 * Clase base abstracta que agrupa los atributos comunes de las personas en el sistema.
 * Implementa la interfaz Registrable.
 */
public abstract class Persona implements Registrable {
    private String nombre;
    private Rut rut;

    public Persona(String nombre, Rut rut) {
        this.nombre = nombre;
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | RUT: " + rut.toString();
    }
}
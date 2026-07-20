package model;

/**
 * Clase que representa a un guía turístico de la agencia.
 * Contiene la especialidad del guía para asignarlo a los distintos tours.
 */
public class Guia extends Persona {
    private String especialidad;

    public Guia(String nombre, Rut rut, String especialidad) {
        super(nombre, rut);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando guia turistico y verificando disponibilidad...");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("--- DATOS DEL GUIA ---");
        System.out.println(super.toString() + " | Especialidad: " + especialidad);
    }
}
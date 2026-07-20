package model;

/**
 * Clase que representa a un cliente de la agencia de turismo.
 * Hereda de la clase abstracta Persona.
 */
public class Cliente extends Persona {
    private String email;

    public Cliente(String nombre, Rut rut, String email) {
        super(nombre, rut);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public void registrar() {
        System.out.println("Registrando nuevo cliente en el sistema turistico...");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("--- DATOS DEL CLIENTE ---");
        System.out.println(super.toString() + " | Email: " + email);
    }
}
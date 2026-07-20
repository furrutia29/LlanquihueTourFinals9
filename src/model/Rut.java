package model;

import utils.RutInvalidoException;

/**
 * Clase que representa y valida un RUT. Se utiliza como composición en la clase Persona.
 */
public class Rut {
    private String numero;

    public Rut(String numero) throws RutInvalidoException {
        // Validación básica para evitar RUTs nulos, vacíos o muy cortos
        if (numero == null || numero.trim().isEmpty() || numero.length() < 8) {
            throw new RutInvalidoException("El RUT ingresado no es válido: " + numero);
        }
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return numero;
    }
}
package utils;

/**
 * Excepción personalizada para manejar errores al ingresar un RUT inválido.
 */
public class RutInvalidoException extends Exception {
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}

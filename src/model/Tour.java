package model;

import utils.Registrable;

/**
 * Clase que representa un producto o servicio turístico de la agencia.
 */
public class Tour implements Registrable {
    private String codigo;
    private String destino;
    private double precio;

    public Tour(String codigo, String destino, double precio) {
        this.codigo = codigo;
        this.destino = destino;
        this.precio = precio;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    @Override
    public void registrar() {
        System.out.println("Tour a " + destino + " agregado al sistema.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Tour: " + destino + " [Codigo: " + codigo + "] - Valor: $" + precio);
    }

    @Override
    public String toString() {
        return destino + " ($" + precio + ")";
    }
}
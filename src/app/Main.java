package app;

import data.ArchivoUtils;
import model.Cliente;
import model.Guia;
import model.Rut;
import model.Tour;
import utils.Registrable;
import utils.RutInvalidoException;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que ejecuta el sistema Llanquihue Tour.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- INICIANDO SISTEMA LLANQUIHUE TOUR ---");

        // Lista polimorfica para agrupar todas las entidades del sistema
        List<Registrable> entidades = new ArrayList<>();

        System.out.println("\n[1] Cargando datos externos...");
        // Carga el catalogo de tours desde el archivo externo y lo agrega a la lista de entidades
        List<Tour> tours = ArchivoUtils.cargarToursDesdeArchivo("datos_tours.txt");
        entidades.addAll(tours);
        System.out.println("Tours cargados en el sistema: " + tours.size());

        System.out.println("\n[2] Registrando usuarios del sistema...");
        try {
            Rut rutCliente = new Rut("18123456-7");
            Cliente cliente1 = new Cliente("Juan Perez", rutCliente, "jperez@correo.cl");
            entidades.add(cliente1);

            Rut rutGuia = new Rut("15987654-3");
            Guia guia1 = new Guia("Carlos Guia", rutGuia, "Alta Montana");
            entidades.add(guia1);

        } catch (RutInvalidoException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        }

        System.out.println("\n--- EJECUTANDO ACCIONES POLIMORFICAS ---");
        // Recorremos la lista y ejecutamos el metodo registrar de cada objeto
        for (Registrable entidad : entidades) {
            entidad.registrar();
        }

        System.out.println("\n--- FILTRANDO SOLO CLIENTES (USO DE INSTANCEOF) ---");
        // Recorremos la lista polimorfica y filtramos para mostrar solo los objetos de tipo Cliente
        for (Registrable entidad : entidades) {
            if (entidad instanceof Cliente) {
                entidad.mostrarDatos();
            }
        }
    }
}
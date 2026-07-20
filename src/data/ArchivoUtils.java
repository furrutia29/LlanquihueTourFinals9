package data;

import model.Tour;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase utilitaria encargada de la lectura de datos desde archivos externos (.txt).
 */
public class ArchivoUtils {

    public static List<Tour> cargarToursDesdeArchivo(String rutaArchivo) {
        List<Tour> toursCargados = new ArrayList<>();

        // Lee el archivo linea por linea y separa los datos separados por coma
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 3) {
                    String codigo = datos[0].trim();
                    String destino = datos[1].trim();
                    double precio = Double.parseDouble(datos[2].trim());
                    toursCargados.add(new Tour(codigo, destino, precio));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al procesar el archivo: " + e.getMessage());
        }

        return toursCargados;
    }
}
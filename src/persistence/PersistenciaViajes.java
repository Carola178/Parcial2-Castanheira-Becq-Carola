package persistence;

import java.io.IOException;
import model.ViajeTemporal;
import parcial2.LibroDeViajes;

public class PersistenciaViajes {

    public static void guardarLibroCSV(LibroDeViajes<?> libro, String path) {
        try {
            libro.guardarCSV(path);
        } catch (IOException e) {
            System.err.println("Error al guardar CSV: " + e.getMessage());
        }
    }

    public static LibroDeViajes<ViajeTemporal> cargarLibroViajesCSV(String path) {
        LibroDeViajes<ViajeTemporal> libro = new LibroDeViajes<>();

        try {
            libro.cargarCSVViajes(path);
        } catch (IOException e) {
            System.out.println("Error al cargar CSV: " + e.getMessage());
        }

        return libro;
    }
}




    


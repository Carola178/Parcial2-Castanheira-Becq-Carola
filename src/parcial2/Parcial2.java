package parcial2;

import java.io.IOException;
import model.DestinoTemporal;
import model.ViajeTemporal;

public class Parcial2 {

    public static void main(String[] args) {

        try {
            LibroDeViajes<ViajeTemporal> libro = new LibroDeViajes<>();

            libro.agregar(new ViajeTemporal(1, "Salvar a George McFly", "Marty McFly",
                    DestinoTemporal.HILL_VALLEY_1955));

            libro.agregar(new ViajeTemporal(2, "Buscar el Almanaque Deportivo", "Marty McFly",
                    DestinoTemporal.HILL_VALLEY_2015));

            libro.agregar(new ViajeTemporal(3, "Impedir la realidad alternativa de Biff",
                    "Doc Brown", DestinoTemporal.REALIDAD_ALTERNATIVA));

            libro.agregar(new ViajeTemporal(4, "Rescatar a Clara en el puente",
                    "Doc Brown", DestinoTemporal.FAR_WEST_1885));

            libro.agregar(new ViajeTemporal(5, "Restaurar la línea temporal original",
                    "Marty McFly", DestinoTemporal.LINEA_RESTAURADA));

            // --------------------------
            System.out.println("Viajes en el tiempo:");
            libro.paraCadaElemento(System.out::println);

            // --------------------------
            System.out.println("\nViajes a 1955:");
            libro.filtrar(v -> v.getDestino() == DestinoTemporal.HILL_VALLEY_1955)
                 .forEach(System.out::println);

            // --------------------------
            System.out.println("\nViajes que contienen 'almanaque':");
            libro.filtrar(v -> v.getDescripcion().toLowerCase().contains("almanaque"))
                 .forEach(System.out::println);

            // --------------------------
            System.out.println("\nViajes ordenados por ID (orden natural):");
            libro.ordenar();   // usa compareTo() natural de ViajeTemporal
            libro.paraCadaElemento(System.out::println);

            // --------------------------
            System.out.println("\nViajes ordenados por descripción:");
            libro.ordenar((a, b) -> a.getDescripcion().compareTo(b.getDescripcion()));
            libro.paraCadaElemento(System.out::println);

            // --------------------------
            libro.serializar("src/data/viajes.dat");

            LibroDeViajes<ViajeTemporal> libroBin =
                    LibroDeViajes.deserializar("src/data/viajes.dat");

            System.out.println("\nViajes cargados desde archivo binario:");
            libroBin.paraCadaElemento(System.out::println);

            // --------------------------
            libro.guardarCSV("src/data/viajes.csv");

            LibroDeViajes<ViajeTemporal> libroCSV = new LibroDeViajes<>();
            libroCSV.cargarCSVViajes("src/data/viajes.csv");

            System.out.println("\nViajes cargados desde archivo CSV:");
            libroCSV.paraCadaElemento(System.out::println);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}



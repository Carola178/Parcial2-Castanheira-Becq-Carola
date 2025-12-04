package parcial2;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class LibroDeViajes<V extends CSVSerializable & Comparable<V>> implements Serializable {

    private ArrayList<V> viajes = new ArrayList<>();


    public void agregar(V v) {
        viajes.add(v);
    }

    public V obtenerPorIndice(int indice) {
        return viajes.get(indice);
    }

    public void eliminarPorIndice(int indice) {
        viajes.remove(indice);
    }


    public void paraCadaElemento(Consumer<V> accion) {
        for (V v : viajes) accion.accept(v);
    }

    public List<V> filtrar(Predicate<V> criterio) {
        ArrayList<V> resultado = new ArrayList<>();
        for (V v : viajes) {
            if (criterio.test(v)) resultado.add(v);
        }
        return resultado;
    }

    
    public void ordenar() {
        viajes.sort(null);
    }

    public void ordenar(Comparator<V> cmp) {
        viajes.sort(cmp);
    }


    public void serializar(String path) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))) {
            out.writeObject(viajes);
        }
    }

    public static <V extends CSVSerializable & Comparable<V>>
    LibroDeViajes<V> deserializar(String path)
            throws IOException, ClassNotFoundException {

        LibroDeViajes<V> libro = new LibroDeViajes<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path))) {
            libro.viajes = (ArrayList<V>) in.readObject();
        }
        return libro;
    }


    public void guardarCSV(String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (V v : viajes) {
                bw.write(v.toCSV());
                bw.newLine();
            }
        }
    }

    public void cargarCSVViajes(String path) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                V v = (V) model.ViajeTemporal.fromCSV(linea);
                agregar(v);
            }
        }
    }
}

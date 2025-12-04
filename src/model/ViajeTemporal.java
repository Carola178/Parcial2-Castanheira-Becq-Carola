package model;

import parcial2.CSVSerializable;

public class ViajeTemporal implements CSVSerializable, Comparable<ViajeTemporal> {

    private int id;
    private String descripcion;
    private String viajero;
    private DestinoTemporal destino;

    public ViajeTemporal(int id, String descripcion, String viajero, DestinoTemporal destino) {
        this.id = id;
        this.descripcion = descripcion;
        this.viajero = viajero;
        this.destino = destino;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getViajero() {
        return viajero;
    }

    public DestinoTemporal getDestino() {
        return destino;
    }


    @Override
    public String toCSV() {
        return id + "," + descripcion + "," + viajero + "," + destino;
    }

    public static ViajeTemporal fromCSV(String linea) {
        String[] p = linea.split(",");
        return new ViajeTemporal(
                Integer.parseInt(p[0]),
                p[1],
                p[2],
                DestinoTemporal.valueOf(p[3])
        );
    }

    @Override
    public int compareTo(ViajeTemporal otro) {
        return Integer.compare(this.id, otro.id);
    }

    @Override
    public String toString() {
        return "ViajeTemporal{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", viajero='" + viajero + '\'' +
                ", destino=" + destino +
                '}';
    }
}


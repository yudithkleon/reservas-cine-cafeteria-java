package cine;

public class Sala {
    private int id;
    private String tipo; // 2D, 3D, IMAX...
    private int capacidad;
    private int ocupados;

    public Sala(int id, String tipo, int capacidad) {
        this.id = id;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.ocupados = 0;
    }

    public boolean ocuparAsiento() {
        if (ocupados < capacidad) {
            ocupados++;
            return true;
        }
        return false;
    }

    public void mostrarEstado() {
        System.out.println("Sala ID: " + id + " | Tipo: " + tipo);
        System.out.println("Capacidad total: " + capacidad);
        System.out.println("Asientos ocupados: " + ocupados);
        System.out.println("-----------------------------");
    }
}

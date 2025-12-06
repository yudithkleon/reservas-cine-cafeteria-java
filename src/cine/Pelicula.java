package cine;

public class Pelicula {
    private String titulo;
    private String genero;
    private int duracion; // minutos
    private int entradasDisponibles;

    public Pelicula(String titulo, String genero, int duracion, int entradasDisponibles) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.entradasDisponibles = entradasDisponibles;
    }

    public boolean venderEntrada() {
        if (entradasDisponibles > 0) {
            entradasDisponibles--;
            return true;
        }
        return false;
    }

    public void mostrarInfo() {
        System.out.println("Pelicula: " + titulo);
        System.out.println("Genero: " + genero);
        System.out.println("Duración: " + duracion + " min");
        System.out.println("Entradas disponibles: " + entradasDisponibles);
        System.out.println("-----------------------------");
    }
}


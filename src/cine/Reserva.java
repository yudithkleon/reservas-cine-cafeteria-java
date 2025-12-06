package cine;

public class Reserva {
    private Pelicula pelicula;
    private Sala sala;
    private String cliente;

    public Reserva(Pelicula pelicula, Sala sala, String cliente) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.cliente = cliente;
    }

    public void procesar() {
        boolean okPelicula = pelicula.venderEntrada();
        boolean okSala = sala.ocuparAsiento();

        if (okPelicula && okSala) {
            System.out.println("Reserva procesada para: " + cliente);
        } else {
            System.out.println("No fue posible procesar la reserva para: " + cliente);
        }
        System.out.println("-----------------------------");
    }

    public void mostrarDetalle() {
        System.out.println("Detalle Reserva - Cliente: " + cliente);
        pelicula.mostrarInfo();
        sala.mostrarEstado();
    }
}

import cafeteria.Cafeteria;
import cafeteria.Pedido;
import cafeteria.Producto;
import cine.Pelicula;
import cine.Reserva;
import cine.Sala;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");
        System.out.println("========== CINE ==========");

        Pelicula pelicula = new Pelicula("Avatar 2", "Ciencia Ficción", 190, 5);
        Sala sala = new Sala(1, "3D", 3);

        Reserva r1 = new Reserva(pelicula, sala, "Ana");
        Reserva r2 = new Reserva(pelicula, sala, "Carlos");
        Reserva r3 = new Reserva(pelicula, sala, "Maria");
        Reserva r4 = new Reserva(pelicula, sala, "Luis");

        r1.procesar();
        r2.procesar();
        r3.procesar();
        r4.procesar();

        System.out.println("Ficha actualizada de la película:");
        pelicula.mostrarInfo();

        System.out.println("Estado actualizado de la sala:");
        sala.mostrarEstado();


        System.out.println("\n========== CAFETERIA ==========");

        Producto cafe = new Producto("Café", 3000);
        Producto te = new Producto("Té", 2500);
        Producto pastel = new Producto("Pastel", 5000);

        Pedido p1 = new Pedido(1, cafe, 2);
        Pedido p2 = new Pedido(2, te, 1);
        Pedido p3 = new Pedido(3, pastel, 3);

        Cafeteria laCafeteria = new Cafeteria("Café Las Leonas");

        laCafeteria.agregarPedido(p1);
        laCafeteria.agregarPedido(p2);
        laCafeteria.agregarPedido(p3);


        p1.entregar();
        p3.entregar();

        laCafeteria.mostrarPedidos();
        laCafeteria.mostrarVentasTotales();

        System.out.println("\nUnidades vendidas por producto:");
        cafe.mostrarInfo();
        te.mostrarInfo();
        pastel.mostrarInfo();
    }
}
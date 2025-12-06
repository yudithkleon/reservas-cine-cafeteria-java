package cafeteria;

import java.util.ArrayList;

public class Cafeteria {
    private String nombre;
    private ArrayList<Pedido> pedidos;

    public Cafeteria(String nombre) {
        this.nombre = nombre;
        this.pedidos = new ArrayList<>();
    }

    public void agregarPedido(Pedido p) {
        pedidos.add(p);
    }

    public void mostrarPedidos() {
        System.out.println("Pedidos registrados en " + nombre + ":");
        for (Pedido p : pedidos) {
            p.mostrarDetalle();
        }
    }

    public void mostrarVentasTotales() {
        double total = 0;
        for (Pedido p : pedidos) {
            total += p.getTotalIfEntregado();
        }
        System.out.println("Ventas totales de cafetería " + nombre + ": " + total);
    }
}


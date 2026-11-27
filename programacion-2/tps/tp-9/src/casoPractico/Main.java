package casoPractico;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TP 9: Genéricos ===\n");

        // --- Productos y carrito ---
        System.out.println("--- 1. Productos y carrito ---");
        Producto<String> notebook = new Producto<>("P-001", "Notebook", 850000);
        Producto<String> mouse = new Producto<>("P-002", "Mouse", 15000);
        Producto<String> teclado = new Producto<>("P-003", "Teclado", 32000);

        Carrito<Producto<String>> carrito = new Carrito<>();
        carrito.agregar(notebook);
        carrito.agregar(mouse);
        carrito.agregar(teclado);
        carrito.mostrarContenido();

        System.out.println("\nBorrando el mouse del carrito...");
        carrito.eliminar(mouse);
        carrito.mostrarContenido();

        // --- Pedidos y ordenamiento ---
        System.out.println("\n--- 2. Pedidos y ordenamiento ---");
        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(new Pedido(101, 15000, LocalDate.of(2026, 3, 12)));
        pedidos.add(new Pedido(102, 850000, LocalDate.of(2026, 1, 5)));
        pedidos.add(new Pedido(103, 32000, LocalDate.of(2026, 2, 20)));

        System.out.println("Pedidos originales:");
        mostrarPedidos(pedidos);

        Collections.sort(pedidos); // usa Comparable -> por total
        System.out.println("\nOrdenados por total (Comparable):");
        mostrarPedidos(pedidos);

        Collections.sort(pedidos, new ComparadorPorFecha());
        System.out.println("\nOrdenados por fecha (Comparator):");
        mostrarPedidos(pedidos);

        // --- El buscador ---
        System.out.println("\n--- 3. Buscador ---");
        Buscador<Pedido, Integer> buscador = new Buscador<>();

        Optional<Pedido> encontrado = buscador.buscar(pedidos, 102);
        if (encontrado.isPresent()) {
            System.out.println("Pedido encontrado: " + encontrado.get());
        } else {
            System.out.println("El pedido no existe.");
        }

        Optional<Pedido> inexistente = Buscador.buscarPorId(pedidos, 999);
        if (inexistente.isPresent()) {
            System.out.println("Pedido encontrado: " + inexistente.get());
        } else {
            System.out.println("El pedido con ID 999 no existe.");
        }
    }

    private static void mostrarPedidos(List<Pedido> pedidos) {
        for (Pedido pedido : pedidos) {
            System.out.println("  " + pedido);
        }
    }
}

/*
 * //REPO URL: https://github.com/mercadogabriel91/tec-programacion/tree/master/programacion-2/tps/tp-9/src
 */

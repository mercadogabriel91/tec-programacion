package casoPractico;

import java.util.ArrayList;
import java.util.List;

public class Carrito<T extends Producto<?>> {
    private final List<T> productos = new ArrayList<>();

    public void agregar(T producto) {
        if (producto == null) {
            System.out.println("Error: no podes agregar un producto null.");
            return;
        }
        productos.add(producto);
        System.out.println("Agregado: " + producto.getNombre());
    }

    public void eliminar(T producto) {
        if (producto == null) {
            System.out.println("Error: no se puede eliminar un producto null.");
            return;
        }
        if (productos.remove(producto)) {
            System.out.println("Eliminado: " + producto.getNombre());
        } else {
            System.out.println("El producto no estaba en el carrito: " + producto.getNombre());
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (T producto : productos) {
            total += producto.getPrecio();
        }
        return total;
    }

    public List<T> getProductos() {
        return productos;
    }

    public void mostrarContenido() {
        System.out.println("Contenido del carrito:");
        for (T producto : productos) {
            System.out.println("  - " + producto);
        }
        System.out.println("Total: $" + String.format("%.2f", calcularTotal()));
    }
}

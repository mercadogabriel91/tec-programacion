package casoPractico;

public class Producto<T> implements Identificable<T> {
    private T id;
    private String nombre;
    private double precio;

    public Producto(T id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        setPrecio(precio);
    }

    @Override
    public T getID() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            System.out.println("Error: el precio de " + nombre + " no puede ser negativo.");
            return;
        }
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Producto{id=" + id + ", nombre='" + nombre + "', precio="
                + String.format("%.2f", precio) + "}";
    }
}

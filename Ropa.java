
/**
 * Clase Ropa.
 * Hereda de Producto e implementa Inventariable.
 */
public class Ropa extends Producto implements Inventariable {

    private String talla;
    private String color;

    // Constructor de productos de ropa
    public Ropa(int id, String nombre, double precio,
                int cantidad, String talla, String color) {

        super(id, nombre, precio, cantidad);
        this.talla = talla;
        this.color = color;
    }

    // Mostrar información de la ropa
    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo: Ropa");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Existencias: " + cantidad);
        System.out.println("Talla: " + talla);
        System.out.println("Color: " + color);
    }

    // Agregar productos al inventario
    @Override
    public void agregarStock(int cantidad) {
        actualizarInventario(cantidad);
    }

    // Retirar productos del inventario
    @Override
    public void retirarStock(int cantidad) {
        if (cantidad > 0 && cantidad <= this.cantidad) {
            this.cantidad -= cantidad;
        } else {
            System.out.println("No hay suficiente inventario.");
        }
    }
}

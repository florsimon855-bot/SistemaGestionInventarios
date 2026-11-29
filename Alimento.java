
/**
 * Clase Alimento.
 * Hereda de Producto e implementa Inventariable.
 */
public class Alimento extends Producto implements Inventariable {

    private String fechaCaducidad;

    // Constructor de productos alimenticios
    public Alimento(int id, String nombre, double precio,
                    int cantidad, String fechaCaducidad) {

        super(id, nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    // Mostrar información del alimento
    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo: Alimento");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Existencias: " + cantidad);
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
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

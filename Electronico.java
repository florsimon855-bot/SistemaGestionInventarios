
/**
 * Clase Electronico.
 * Hereda los atributos y métodos de Producto
 * e implementa la interfaz Inventariable.
 */
public class Electronico extends Producto implements Inventariable {

    private int garantiaMeses;

    // Constructor de productos electrónicos
    public Electronico(int id, String nombre, double precio,
                       int cantidad, int garantiaMeses) {

        super(id, nombre, precio, cantidad);
        this.garantiaMeses = garantiaMeses;
    }

    // Implementación del método abstracto
    @Override
    public void mostrarInformacion() {
        System.out.println("Producto electrónico: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Existencias: " + cantidad);
        System.out.println("Garantía: " + garantiaMeses + " meses");
    }

    // Agregar unidades al inventario
    @Override
    public void agregarStock(int cantidad) {
        actualizarInventario(cantidad);
    }

    // Retirar unidades del inventario
    @Override
    public void retirarStock(int cantidad) {
        if (cantidad > 0 && cantidad <= this.cantidad) {
            this.cantidad -= cantidad;
        } else {
            System.out.println("No hay suficiente inventario.");
        }
    }
}

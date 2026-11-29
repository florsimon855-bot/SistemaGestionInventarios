
/**
 * Interfaz Inventariable.
 * Define las operaciones para gestionar las existencias.
 */
public interface Inventariable {

    // Método para agregar unidades al inventario
    void agregarStock(int cantidad);

    // Método para retirar unidades del inventario
    void retirarStock(int cantidad);
}

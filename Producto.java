
/**
 * Clase abstracta Producto.
 * Define las características comunes de todos los productos.
 */
public abstract class Producto {

    // Atributos comunes de los productos
    protected int id;
    protected String nombre;
    protected double precio;
    protected int cantidad;

    // Constructor de la clase
    public Producto(int id, String nombre, double precio, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Método abstracto que implementará cada tipo de producto
    public abstract void mostrarInformacion();

    // Método para actualizar la cantidad disponible
    public void actualizarInventario(int cantidad) {
        this.cantidad += cantidad;
    }

    // Método para mostrar el nombre del producto
    public String getNombre() {
        return nombre;
    }
}

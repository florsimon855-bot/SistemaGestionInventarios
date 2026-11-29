
/**
 * Programa principal del Sistema de Gestión de Inventarios.
 * Aquí se demuestra el polimorfismo.
 */
public class Main {

    public static void main(String[] args) {

        // Crear productos de diferentes tipos
        Producto producto1 = new Electronico(
            1, "Laptop", 12500.00, 10, 12
        );

        Producto producto2 = new Alimento(
            2, "Leche", 28.50, 20, "15/12/2026"
        );

        Producto producto3 = new Ropa(
            3, "Playera", 199.00, 15, "M", "Azul"
        );

        // Arreglo de productos utilizando polimorfismo
        Producto[] inventario = {
            producto1, producto2, producto3
        };

        // Mostrar información de todos los productos
        System.out.println("SISTEMA DE GESTION DE INVENTARIOS");
        System.out.println("--------------------------------");

        for (Producto producto : inventario) {
            producto.mostrarInformacion();
            System.out.println("--------------------------------");
        }

        // Probar las operaciones del inventario
        Inventariable operacion = (Inventariable) producto1;

        operacion.agregarStock(5);
        System.out.println("Se agregaron 5 unidades a la Laptop.");

        operacion.retirarStock(2);
        System.out.println("Se retiraron 2 unidades de la Laptop.");

        // Mostrar inventario actualizado
        producto1.mostrarInformacion();
    }
}

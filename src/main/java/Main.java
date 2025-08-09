// Main.java
import model.Carrito;
import model.Producto;
import controller.CajeroController;

public class Main {
    public static void main(String[] args) {
        // se crea el producto
        Producto leche = new Producto("Leche", 2.5);
        Producto pan = new Producto("Pan", 1.0);

        // se llena el carrito
        Carrito carrito = new Carrito();
        carrito.agregarItem(leche, 3);
        carrito.agregarItem(pan, 2);

        // se procesa la compra
        CajeroController cajero = new CajeroController();
        cajero.procesarCompra(carrito, "efectivo");
    }
}
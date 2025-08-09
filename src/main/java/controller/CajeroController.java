package controller;

import model.Carrito;
import service.Pago;
import service.InventarioService;
import util.GestorInventario;

// el intermediario maneja las operaciones del sistema => controlador
// Bajo acoplamiento:  no sabe cómo se procesa el pago, solo usa "Pago"

public class CajeroController {
    private final Pago pago;
    private final InventarioService inventarioService;

    public CajeroController() {
        this.pago = new Pago();
        this.inventarioService = new InventarioService();
    }

    public void procesarCompra(Carrito carrito, String metodoPago) {
        double total = carrito.calcularTotal();
        pago.procesarPago(total, metodoPago);
        GestorInventario.actualizar(carrito);
        imprimirRecibo(carrito, total);
    }

    private void imprimirRecibo(Carrito carrito, double total) {
        System.out.println("\nRECIBO DE COMPRA:");
        carrito.getItems().forEach(item ->
                System.out.printf("- %s x%d: $%.2f%n",
                        item.getProducto().getNombre(),
                        item.getCantidad(),
                        item.getSubtotal()));
        System.out.printf("TOTAL: $%.2f%n", total);
    }
}
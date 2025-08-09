
package service;
//  Alta cohesion: solo actualiza el inventario.
import model.Carrito;

public class InventarioService {
    public void actualizarInventario(Carrito carrito) {
        System.out.println("Inventario actualizado con los productos comprados");
    }
}
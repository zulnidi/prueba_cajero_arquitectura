
package util;
//Alta cohesion: solo esta entre el cajero y el inventario
// indireccion: actúa como puente entre CajeroController y el inventario
import model.Carrito;

public class GestorInventario {
    public static void actualizar(Carrito carrito) {
        System.out.println("Actualizando niveles de inventario...");
    }
}
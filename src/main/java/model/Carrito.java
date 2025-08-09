package model;
// esta clase es el experto en la informacion: calcula el total ya que contiene los ítems
// crea instancias de ItemCarrito porque los contiene siendo asi tambien creador
import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private final List<CodigoCarrito> items = new ArrayList<>();

    public void agregarItem(Producto p, int cantidad) {
        items.add(new CodigoCarrito(p, cantidad));
    }

    public double calcularTotal() {
        return items.stream().mapToDouble(CodigoCarrito::getSubtotal).sum();
    }

    public List<CodigoCarrito> getItems() { return items; }
}
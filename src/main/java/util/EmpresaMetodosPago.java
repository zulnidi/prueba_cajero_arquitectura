
package util;
// esta crea los métodos de pago porque es su única responsabilidad haciendola el creator
//no existe en el mundo real, pero es útil para crear objetos de pago => fabricacion pura
import service.MetodoPago;
import service.PagoEfectivo;
import service.PagoTarjeta;

public class EmpresaMetodosPago {
    public static MetodoPago getMetodo(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "efectivo" -> new PagoEfectivo();
            case "tarjeta" -> new PagoTarjeta();
            default -> throw new IllegalArgumentException("Método no soportado");
        };
    }
}
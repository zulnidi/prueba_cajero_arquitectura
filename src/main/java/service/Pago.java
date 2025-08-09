
package service;

// Bajo acoplamiento: este depende de la interfaz MetodoPago, no de PagoEfectivo o PagoTarjeta
// Alta cohesion: solo procesa pagos.
import util.EmpresaMetodosPago;

public class Pago {
    public void procesarPago(double monto, String metodo) {
        MetodoPago pago = EmpresaMetodosPago.getMetodo(metodo);
        pago.pagar(monto);
    }
}
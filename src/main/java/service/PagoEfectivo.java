
package service;
// PagoEfectivo y PagoTarjeta implementan MetodoPago, pero cada uno procesa el pago diferente => polimorfismo
public class PagoEfectivo implements MetodoPago {
    @Override
    public void pagar(double monto) {
        System.out.println("Pagado en efectivo: $" + monto);
    }
}
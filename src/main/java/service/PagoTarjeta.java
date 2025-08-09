
package service;
// PagoEfectivo y PagoTarjeta implementan MetodoPago, pero cada uno procesa el pago diferente =< polimorfismo
public class PagoTarjeta implements MetodoPago {
    @Override
    public void pagar(double monto) {
        System.out.println("Pagado con tarjeta: $" + monto);
    }
}
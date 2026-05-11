package target;

import cliente.pasarelaPago;

public class tienda {
    private final pasarelaPago pago;

    public tienda(pasarelaPago pago) {
        this.pago = pago;
    }

    public void realizarPago(double monto, String moneda) {
        System.out.println("[REALIZAR PAGO] realizando pago de: monto= "+monto+ " moneda= "+moneda + "\n");
        pago.procesarPago(monto,moneda);
    }
}

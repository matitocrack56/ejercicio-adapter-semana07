package adapter;

import adapte.legacyPaylib;
import cliente.pasarelaPago;

public class legacyPayAdapter implements pasarelaPago {
    private final legacyPaylib legacylib;

    public legacyPayAdapter(legacyPaylib legacylib) {
        this.legacylib = legacylib;
    }

    @Override
    public void procesarPago(double monto, String moneda) {
        int centavos = (int)(monto * 100);

        String codigoDivisa;
        switch (moneda.toLowerCase()) {
            case "soles":
                codigoDivisa = "PEN";
                break;

            case "dolares":
                codigoDivisa = "USD";
                break;

            case "euros":
                codigoDivisa = "EUR";
                break;

            default:
                codigoDivisa = "DESCONOCIDO";
        }

        System.out.println("[====ADAPTER======]");
        System.out.println("Monto original: " + monto + " " + moneda);
        System.out.println("Convertido a: " + centavos + " centavos");
        System.out.println("Código divisa: " + codigoDivisa +"\n");

        legacylib.realizarTransaccion(centavos, codigoDivisa);
    }
}

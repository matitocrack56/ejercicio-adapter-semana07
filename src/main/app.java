package main;

import adapte.legacyPaylib;
import adapter.legacyPayAdapter;
import cliente.pasarelaPago;
import target.tienda;

public class app {

    static void main(String[] args) {
        System.out.println("======= SISTEMA DE PAGOS =======");

        legacyPaylib legacy = new legacyPaylib();
        pasarelaPago adaptador = new legacyPayAdapter(legacy);
        tienda tiendaOnline = new tienda(adaptador);

        tiendaOnline.realizarPago(10.50, "soles");
        tiendaOnline.realizarPago(25.75, "dolares");
        tiendaOnline.realizarPago(50.20, "euros");

    }
}

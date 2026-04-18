package ude.edu.pa2.api.ejecucion;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;
import ude.edu.pa2.api.bodega.PagoEfectivo;
import ude.edu.pa2.api.bodega.PagoTarjetaCredito;
import ude.edu.pa2.api.bodega.Pedido;
import ude.edu.pa2.api.bodega.PedidoService;
import ude.edu.pa2.api.deber.BancaService;
import ude.edu.pa2.api.deber.Transferencia;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        
     

       Quarkus.run(App.class,args);
    }

    
    public static class App implements QuarkusApplication{
        
        //modelos IoC
        //1.DI
        @Inject
        private PedidoService pedidoService;
        
         @Inject
        private BancaService bancaService;
        //2. service Locator (Lookup) 

        //private PedidoService pedidoService = CDI.current().select(PedidoService.class).get();
       
        @Inject
        private PagoTarjetaCredito pagoTC;

        @Inject
        private PagoEfectivo pagoE;
        
        @Override
        public int run(String... args) {
        
        System.out.println("------TALLER PEDIDO------");

        //caso 1 (>100)
       
        System.out.println("------caso 1 >100 con tarjeta ");
        Pedido pedido = new Pedido("Genessis Molina", "Computadora", 200.0, "gamolinam@example.com");
        pedidoService.registrar(pedido, pagoTC);

        //caso 2 (<=100)
        System.out.println("------caso 2 <=100 con efectivo");
         Pedido pedido2 = new Pedido("Genessis Molina", "Lampara", 90.0, "gamolinam@example.com");
        pedidoService.registrar(pedido2, pagoE);

        // caso 3 (50)
        System.out.println("------caso 3 <50 con efectivo ");
        Pedido pedido3 = new Pedido("Genessis Molina", "coca cola", 40.0, "gamolinam@example.com");
        pedidoService.registrar(pedido3, pagoE);

        // Caso 4: Sin destino (Debe salir Comprobante Físico)
        System.out.println("------caso 4 sin destino o null ");
        Pedido pedido4 = new Pedido("Genessis Molina", "Coca Cola", 40.0, null);
        pedidoService.registrar(pedido4, pagoE);

        // Caso 5: Con destino (Debe salir Comprobante PDF)
        System.out.println("------caso 5 con destino ");
        Pedido pedido5 = new Pedido("Genessis Molina", "Laptop Omen", 1500.0, "gamolinam@example.com");
        pedidoService.registrar(pedido5, pagoTC);


        System.out.println("\n-----------------------------------\n");

        System.out.println("------DEBER------");
        Transferencia transferencia = new Transferencia("2210221", "302321", 120, "099901000", 500);
        this.bancaService.validar(transferencia);
 
        return 0;
        }
    }

}

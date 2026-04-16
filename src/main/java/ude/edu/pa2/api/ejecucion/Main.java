package ude.edu.pa2.api.ejecucion;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;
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
       /*  @Inject
        private PedidoService pedidoService;
        
        */

         @Inject
        private BancaService bancaService;
        //2. service Locator (Lookup) 

        //private PedidoService pedidoService = CDI.current().select(PedidoService.class).get();
       
        
        @Override
        public int run(String... args) {
        
        System.out.println("------TALLER PEDIDO------");

        //caso 1 (>100)
        PedidoService pedidoService = CDI.current().select(PedidoService.class).get();
        System.out.println("------caso 1 >100");
        Pedido pedido = new Pedido("Genessis Molina", "coca cola", 200.0, "gamolinam@example.com");
        pedidoService.registrar(pedido);

        //caso 2 (<=100)
        System.out.println("------caso 2 <=100");
         Pedido pedido2 = new Pedido("Genessis Molina", "coca cola", 90.0, "gamolinam@example.com");
        pedidoService.registrar(pedido2);

        // caso 3 (50)
        System.out.println("------caso 3 <50");
        Pedido pedido3 = new Pedido("Genessis Molina", "coca cola", 40.0, "gamolinam@example.com");
        pedidoService.registrar(pedido3);


        System.out.println("\n-----------------------------------\n");

        System.out.println("------DEBER------");
        Transferencia transferencia = new Transferencia("2210221", "302321", 120, "099901000", 500);
        this.bancaService.validar(transferencia);
 
        return 0;
        }
    }

}

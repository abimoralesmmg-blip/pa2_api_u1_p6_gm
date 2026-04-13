package ude.edu.pa2.api.ejecucion;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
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
        
        @Inject
        private PedidoService pedidoService;

        @Inject
        private BancaService bancaService;
        
        @Override
        public int run(String... args) {
        
        System.out.println("------TALLER PEDIDO------");
        Pedido pedido = new Pedido("Genessis Molina", "coca cola", 100.0, "gamolinam@example.com");
        this.pedidoService.registrar(pedido);

        System.out.println("\n-----------------------------------\n");

        System.out.println("------DEBER------");
        Transferencia transferencia = new Transferencia("2210221", "302321", 120, "099901000", 500);
        this.bancaService.validar(transferencia);
 
        return 0;
        }
    }

}

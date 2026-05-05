package ude.edu.pa2.api.ejecucion;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;
import ude.edu.pa2.api.bodega.AmbitoAplicacion;
import ude.edu.pa2.api.bodega.AmbitoInject;
import ude.edu.pa2.api.bodega.AmbitoRequest;
import ude.edu.pa2.api.bodega.AmbitoSingleton;
import ude.edu.pa2.api.bodega.ClaseIntermedia;
import ude.edu.pa2.api.bodega.Compra;
import ude.edu.pa2.api.bodega.EstadisticasVentaGlobales;
import ude.edu.pa2.api.bodega.InventarioService;
import ude.edu.pa2.api.bodega.ProcesadorCompraService;
import ude.edu.pa2.api.bodega.ProcesadorVentaLineaService;
import ude.edu.pa2.api.bodega.ProcesadorVentaService;
import ude.edu.pa2.api.bodega.ProcesadorVentaService1;
import ude.edu.pa2.api.bodega.ProcesadorVentaServiceTiempo;
import ude.edu.pa2.api.bodega.Venta;
import ude.edu.pa2.api.deber4.ProcesadorImpuestoService;


@QuarkusMain
public class Main {


    public static void main(String... args) {
        
       Quarkus.run(App.class,args);
    }

    
    public static class App implements QuarkusApplication{

     @Inject
    private ProcesadorCompraService compraService;
    @Inject
    private ProcesadorImpuestoService impuestoService;
        
        @Override
        public int run(String... args) {
        
            Compra comp1= new Compra("Genessis Molina", Double.valueOf(100));
            this.compraService.procesa(comp1);


            System.out.println("*****DEBER4: Extensiones******");
            Compra comp2= new Compra("Genessis Molina", Double.valueOf(200));
            this.impuestoService.procesa(comp2);
            return 0;

        }
    }

}

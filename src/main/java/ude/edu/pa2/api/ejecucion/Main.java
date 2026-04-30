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
import ude.edu.pa2.api.bodega.EstadisticasVentaGlobales;
import ude.edu.pa2.api.bodega.InventarioService;
import ude.edu.pa2.api.bodega.ProcesadorVentaLineaService;
import ude.edu.pa2.api.bodega.ProcesadorVentaService;
import ude.edu.pa2.api.bodega.ProcesadorVentaService1;
import ude.edu.pa2.api.bodega.ProcesadorVentaServiceTiempo;
import ude.edu.pa2.api.bodega.Venta;


@QuarkusMain
public class Main {


    public static void main(String... args) {
        
       Quarkus.run(App.class,args);
    }

    
    public static class App implements QuarkusApplication{

     @Inject
    private ProcesadorVentaServiceTiempo procesadorVentaServiceTiempo;
    @Inject
    private InventarioService inventario;
        
        @Override
        public int run(String... args) {
        
            System.out.println("\nTaller con tiempo Service");
            Venta v1 = new Venta("Genessis Molina", 80);
            this.procesadorVentaServiceTiempo.procesar(v1);
           // this.procesadorVentaServiceTiempo.reProcesar(v1);
            
            System.out.println("\nTaller con Registrar Service");
            this.inventario.registrar(v1);

            return 0;

        }
    }

}

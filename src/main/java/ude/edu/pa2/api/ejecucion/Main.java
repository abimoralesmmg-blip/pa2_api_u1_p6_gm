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
import ude.edu.pa2.api.bodega.ProcesadorVentaService;
import ude.edu.pa2.api.bodega.Venta;


@QuarkusMain
public class Main {


    public static void main(String... args) {
        
       Quarkus.run(App.class,args);
    }

    
    public static class App implements QuarkusApplication{

     @Inject
    private ProcesadorVentaService procesadorVentaService;

    @Inject
    private EstadisticasVentaGlobales estadisticasVentaGlobales;
        
        @Override
        public int run(String... args) {
        
            Venta v1 = new Venta("Genessis Molina", 80);
            this.procesadorVentaService.procesar(v1);

             Venta v2 = new Venta("Erika Morales", 20);
            this.procesadorVentaService.procesar(v2);

             Venta v3 = new Venta("Marco Sandoval", 30);
            this.procesadorVentaService.procesar(v3);

            this.estadisticasVentaGlobales.mostrarEstadisticasGlobales();
            return 0;

        }
    }

}

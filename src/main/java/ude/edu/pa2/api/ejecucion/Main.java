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
import ude.edu.pa2.api.bodega.ProcesadorVentaLineaService;
import ude.edu.pa2.api.bodega.ProcesadorVentaService;
import ude.edu.pa2.api.bodega.ProcesadorVentaService1;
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

    @Inject
    private ProcesadorVentaService1 procesadorVentaService1;

    @Inject
    private ProcesadorVentaLineaService linea;
        
        @Override
        public int run(String... args) {
        
            System.out.println("--------CON PEDIDOVENTASERVICE--------");
            Venta v1 = new Venta("Genessis Molina", 80);
            this.procesadorVentaService.procesar(v1);

             Venta v2 = new Venta("Erika Morales", 20);
            this.procesadorVentaService.procesar(v2);

             Venta v3 = new Venta("Marco Sandoval", 30);
            this.procesadorVentaService.procesar(v3);

            System.out.println("--------CON PEDIDOVENTASERVICE1--------");

            Venta v4 = new Venta("Alexandra Morales", 40);
            this.procesadorVentaService1.procesar(v4);

            Venta v5 = new Venta("Gioconda Morales", 40);
            this.procesadorVentaService1.procesar(v5);

            Venta v6 = new Venta("Jhon Fuertes", 70);
            this.procesadorVentaService1.procesar(v6);

        
            System.out.println("--------CON EL SEGUNDO PROCESADORVENTALINEASERVICE--------");
            Venta v7= new Venta("David Herrera",40);
            this.linea.procesar(v7);

            this.estadisticasVentaGlobales.mostrarEstadisticasGlobales();

            return 0;

        }
    }

}

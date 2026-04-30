package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaServiceTiempo {

    @Inject
    private EstadisticasVentaGlobales estadisticasVentaGlobales;

    //Se intercepta y se ejecuta el interceptor antes del metodo
    @MedirTiempo
    @Log
    public void procesar (Venta venta){
        
        // inicia la venta
        System.out.println("****PROCESANDO VENTA****");
        //consultando el stock de cada item
        // consultando en la base de datos

        //tiempo de demora
        try {
            Thread.sleep(100);
        } catch (Exception e) {
            
        }

        // registro de estadisticas
        this.estadisticasVentaGlobales.registrarVenta(venta.getTotal());
        System.out.println("**** FINAL DE LA VENTA******");

       //this.reProcesar(venta);
    }

    @MedirTiempo
    public void reProcesar (Venta venta){

        // inicia la venta
        System.out.println("****REPROCESANDO VENTA****");
        //consultando el stock de cada item
        // consultando en la base de datos

        //tiempo de demora
        try {
            Thread.sleep(250);
        } catch (Exception e) {
            
        }
        

        // registro de estadisticas
        this.estadisticasVentaGlobales.registrarVenta(venta.getTotal());
        System.out.println("**** FINAL EL REPROCESO******");
    }

}

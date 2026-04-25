package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaService {

    @Inject
    private EstadisticasVentaGlobales estadisticasVentaGlobales;

    //aqui como inyecto TrakingVenta se crea un objeto 
    @Inject
    private TrakingVenta trakingVenta;

    public void procesar (Venta venta){

        this.trakingVenta.reiniciar();
        
        this.trakingVenta.iniciar();
        // inicia la venta
        System.out.println("****PROCESANDO VENTA****");
        //consultando el stock de cada item
        // consultando en la base de datos

        //tiempo de demora
        try {
            Thread.sleep(100);
        } catch (Exception e) {
            
        }
        
        
        // finaliza la venta
        this.trakingVenta.finalizar();

        // registro de estadisticas
        this.estadisticasVentaGlobales.registrarVenta(venta.getTotal());
    }

}

package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InventarioService {
    
    @MedirTiempo
    public void registrar (Venta venta){

        // inicia la venta
        System.out.println("****INICIA EL REGISTRO****");
        //consultando el stock de cada item
        // consultando en la base de datos

        //tiempo de demora
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            
        }
    
        System.out.println("**** FINAL DEL REGISTRO******");
    }



}

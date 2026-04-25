package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;

@ApplicationScoped
public class EstadisticasVentaGlobales {

    private int totalVentas=0;
    private double montoTotalVendido =0;


    public void registrarVenta (double totalVentaIndividual){
        this.totalVentas++;
        this.montoTotalVendido += totalVentaIndividual;
    }

    public void mostrarEstadisticasGlobales (){
        System.out.println("****ESTADISTICAS GLOBALES****");
        System.out.println( "Cantidad de Ventas: "+ this.totalVentas);
        System.out.println("Valor Total vendido: "+ this.montoTotalVendido);
    }
}

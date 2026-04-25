package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;

@Dependent
public class TrakingVenta {

    private long tiempoInicio=0;
    private long tiempoFinal=0;
    private long tiempoEjecucion=0;
    private long tiempoTotalAcumulado=0;
    private int numeroOperaciones=0;

    public void iniciar (){
        this.tiempoInicio= System.currentTimeMillis();
    }

    public void reiniciar (){
        this.tiempoInicio=0;
        this.numeroOperaciones=0;
        this.tiempoTotalAcumulado=0;
    }

    public void finalizar (){
        this.tiempoFinal= System.currentTimeMillis();
        this.tiempoEjecucion = tiempoFinal-tiempoInicio;
        System.out.println("Tiempo de ejecucion: "+ tiempoEjecucion+ " ms");

        this.tiempoTotalAcumulado+=tiempoEjecucion;
        this.numeroOperaciones++;

        System.out.println("Tiempo de ejecucion: "+ this.tiempoEjecucion+ "ms");
        System.out.println("Tiempo acumulado: "+ this.tiempoTotalAcumulado+ "ms");
        System.out.println("Cantidad de operaciones: "+ this.numeroOperaciones);
    }

}

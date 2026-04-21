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
import ude.edu.pa2.api.deber2.ClaseIntermediaVeterinaria;
import ude.edu.pa2.api.deber2.ConfiguracionContable;
import ude.edu.pa2.api.deber2.HistorialClinico;
import ude.edu.pa2.api.deber2.NotificacionCita;


@QuarkusMain
public class Main {

    public static void main(String... args) {
        
       Quarkus.run(App.class,args);
    }

    
    public static class App implements QuarkusApplication{
        
         @Inject
        private AmbitoAplicacion ambitoAplicacion;

        @Inject
        private ClaseIntermedia claseIntermedia;

        @Inject
        private AmbitoRequest ambitoRequest;

        @Inject
        private AmbitoInject ambitoInject;

        @Inject
        private AmbitoSingleton ambitoSingleton;




        @Inject
        private ClaseIntermediaVeterinaria intermedia;
        @Inject
        private ConfiguracionContable contable;
        @Inject
        private HistorialClinico historia;
        @Inject
        private NotificacionCita cita;
        
        @Override
        public int run(String... args) {
        
        System.out.println("*******Ambito ApplicationScoped********** ");
        System.out.println(this.ambitoAplicacion);

        System.out.println(this.ambitoAplicacion.incrementar());
        System.out.println(this.ambitoAplicacion.incrementar());
        System.out.println(this.ambitoAplicacion.incrementar());


        this.claseIntermedia.imprimirObjetoValor();

        /*
        System.out.println("*******Ambito Request********** ");
        System.out.println(this.ambitoRequest.incrementar());
        System.out.println(this.ambitoRequest.incrementar());
        System.out.println(this.ambitoRequest.incrementar());

        */

        System.out.println("*******Ambito Dependent********** ");
        System.out.println(this.ambitoInject.incrementar());
        System.out.println(this.ambitoInject.incrementar());
        System.out.println(this.ambitoInject.incrementar());

        this.claseIntermedia.imprimirObjetoValorInject();

        System.out.println("*******Ambito singleton********** ");
        System.out.println(this.ambitoSingleton.incrementar());
        System.out.println(this.ambitoSingleton.incrementar());
        System.out.println(this.ambitoSingleton.incrementar());

        this.claseIntermedia.imprimirObjetoValorSingleton();





        

       System.out.println(" \n***** DEBER 2: VETERINARIA *****\n");

        System.out.println("--- DESDE MAIN ---");
        System.out.println("Pago 1: " + this.contable.calcularPago(10.0)); 
        System.out.println("Pago 2: " + this.contable.calcularPago(20.0)); 
        System.out.println(this.cita.enviarNotificacion("Loba", "erika@gmail")); 
        System.out.println(this.historia.registrarVisita("Loba")); 

        System.out.println("-----------------------");

        System.out.println("Pago 1: " + this.contable.calcularPago(40.0)); 
        System.out.println("Pago 2: " + this.contable.calcularPago(20.0)); 
        System.out.println(this.cita.enviarNotificacion("Baxter", "erika@gmail")); 
        System.out.println(this.historia.registrarVisita("Baxter")); 


        this.intermedia.imprimirEstado();
        this.intermedia.imprimirEstado();

        return 0;






        }
    }

}

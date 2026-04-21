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

        return 0;

        }
    }

}

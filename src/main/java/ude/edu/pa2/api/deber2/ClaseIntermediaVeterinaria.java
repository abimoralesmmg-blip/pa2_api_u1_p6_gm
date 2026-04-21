package ude.edu.pa2.api.deber2;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClaseIntermediaVeterinaria {

    @Inject
    private ConfiguracionContable contable;
    @Inject 
    private HistorialClinico historia;
    @Inject 
    private NotificacionCita cita;

    public void imprimirEstado() {
        System.out.println("--- DESDE INTERMEDIA ---");
        System.out.println("ID Contable: " + contable);
        System.out.println("Ventas Acumuladas: " + contable.getTotalRecaudado());
        
        System.out.println("ID Cita: " + cita);
        System.out.println(cita.enviarNotificacion("Polar", "genemolina@gmail.com"));

        System.out.println("ID Historia: " + historia);
        System.out.println(historia.registrarVisita("Polar"));
    }
}
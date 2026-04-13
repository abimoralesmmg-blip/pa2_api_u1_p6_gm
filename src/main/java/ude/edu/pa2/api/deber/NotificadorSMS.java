package ude.edu.pa2.api.deber;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class NotificadorSMS {

    public void enviarNotificacion(String numero, String mensaje){
    
        System.out.println("Se envio la notificación al número: "+ numero);
        System.out.println("con el mensaje: "+ mensaje);
    }
    


}

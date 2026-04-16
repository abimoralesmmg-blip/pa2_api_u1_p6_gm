package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class NotificadorSelector {

    @Inject
    private NotificadorMail mail;

    @Inject
    private NotificadorSMS sms;

    @Inject
    private NotificadorWhatssap wat;

    public Notificador seleccionar (double total) {
        if (total >100) {
            return mail;
        }else if(total <50){
        return wat;
        }else {
        return sms;
        }

    }
}

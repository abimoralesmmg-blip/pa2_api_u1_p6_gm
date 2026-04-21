package ude.edu.pa2.api.deber2;

import jakarta.inject.Singleton;

@Singleton
public class NotificacionCita {
    private int contadorAvisos = 0; 

    public String enviarNotificacion(String paciente, String correo) {
        ++contadorAvisos;
        return "Cita #" + contadorAvisos + " registrada para: " + paciente + " en: " + correo;
    }
}

package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Comprobantefisico  implements Comprobante {

    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("-Se envia el Comprobante Fisico al destino: " + destino);
        System.out.println("con el mensaje: " + mensaje);
   
    
    }

}

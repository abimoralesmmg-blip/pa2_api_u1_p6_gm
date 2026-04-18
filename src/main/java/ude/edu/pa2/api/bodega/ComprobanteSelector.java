package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ComprobanteSelector {

    @Inject
    private ComprobantePDF pdf;

    @Inject
    private Comprobantefisico fisico;

    public Comprobante seleccionar(String destino) {
        // Si el destino es nulo o está vacío, mandamos físico
        if (destino == null || destino.isEmpty()) {
            return fisico;
        } else {
            return pdf;
        }
    }
}
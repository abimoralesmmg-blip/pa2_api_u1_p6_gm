package ude.edu.pa2.api.deber4;

import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ude.edu.pa2.api.bodega.Compra;

@ApplicationScoped
public class ProcesadorImpuestoService {

    @Inject
    private Instance<Impuesto> impuestos;

    public void procesa(Compra compra) {
        double total = compra.getSubtotal();
        for (Impuesto imp : impuestos) {
            total = imp.aplicar(total);
            
        }
        
        System.out.println("Su valor a pagar es: " + total);
    }
}

package ude.edu.pa2.api.bodega;

import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorCompraService {

    @Inject
    private Instance<Descuento> descuentos;

    public void procesa(Compra compra) {
        double total = compra.getSubtotal();
        for (Descuento des : descuentos) {
            total =des.aplicar(total);
            
        }
        compra.setTotal(total);
        
        System.out.println("Su valor a pagar es: " + compra.getTotal());
    }
}
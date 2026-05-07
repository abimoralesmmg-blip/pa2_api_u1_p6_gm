package ude.edu.pa2.api.bodega;

import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorCompraService {

    @Inject
    private Instance<Descuento> descuentos;

    @Inject
    private Instance<ValidadorCompra> validadores;

    public void procesa(Compra compra) {
        double total = compra.getSubtotal();

       
        for (Descuento des : descuentos) {
            total = des.aplicar(total);
        }

        for (ValidadorCompra val : validadores) {
            if (!val.validar(total)) {
                System.out.println("Compra no válida, proceso cancelado");
                return; 
            }
        }

        compra.setTotal(total);
        System.out.println("Su valor a pagar es: " + compra.getTotal());
    }
}
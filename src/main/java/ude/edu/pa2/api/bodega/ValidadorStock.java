package ude.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(1)
public class ValidadorStock implements ValidadorCompra {

    @Override
    public boolean validar(double monto) {
        System.out.println("VALIDANDO STOCK");
        if (monto < 1000) {
            System.out.println("Stock insuficiente para procesar la compra");
            return false;
        }
        return true;
    }

}

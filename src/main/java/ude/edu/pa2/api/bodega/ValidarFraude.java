package ude.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class ValidarFraude implements ValidadorCompra {

    @Override
    public boolean validar(double monto) {
        System.out.println("VALIDANDO FRAUDE");
        if (monto > 5000) {
            System.out.println("Compra sospechosa, requiere revisión manual");
            return false;
        }
        return true;
    }

}

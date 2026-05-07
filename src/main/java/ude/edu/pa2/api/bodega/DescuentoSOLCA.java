package ude.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(4)
public class DescuentoSOLCA implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("APLICANDO DESCUENTO SOLCA");
        double valorADescontar = valor * 0.20;
        System.out.println("Valor a descontar: " + valorADescontar);
        return valor - valorADescontar;
        
    }

}

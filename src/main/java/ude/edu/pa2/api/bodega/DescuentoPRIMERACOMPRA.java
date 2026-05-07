package ude.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class DescuentoPRIMERACOMPRA implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("APLICANDO DESCUENTO PRIMERA COMPRA");
        double valorADescontar = valor * 0.05;
        System.out.println("Valor a descontar: " + valorADescontar);
        return  valor - valorADescontar;
        
    }

}

package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoPRIMERACOMPRA implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("APLICANDO DESCUENTO PRIMERA COMPRA");
        double valorADescontar = valor * 0.05;
        System.out.println("Valor a descontar: " + valorADescontar);
        return  valor - valorADescontar;
        
    }

}

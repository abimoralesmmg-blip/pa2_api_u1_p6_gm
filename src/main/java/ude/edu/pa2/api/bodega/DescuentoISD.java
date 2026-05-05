package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoISD implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("APLICANDO DESCUENTO ISD");
        double valorADescontar = valor * 0.10;
        System.out.println("Valor a descontar: " + valorADescontar);
        return valor - valorADescontar;
        
    }

}

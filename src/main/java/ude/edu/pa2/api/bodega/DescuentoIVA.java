package ude.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoIVA  implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("APLICANDO DESCUENTO IVA");
        double valorADescontar = valor * 0.15;
        System.out.println("Valor a descontar: " + valorADescontar);
        return valor - valorADescontar;
        
    }

}

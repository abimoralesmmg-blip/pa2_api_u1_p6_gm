package ude.edu.pa2.api.deber4;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoAranceles implements Impuesto {

    @Override
    public double aplicar(double valor) {
        System.out.println("APLICANDO IMPUESTO ARANCELES");
        double valorAmentar = valor * 0.20;
        System.out.println("Valor de impuesto: " + valorAmentar);
        return valor + valorAmentar;
    }

}

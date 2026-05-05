package ude.edu.pa2.api.deber4;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoICE  implements Impuesto {

    @Override
    public double aplicar(double valor) {
        System.out.println("APLICANDO IMPUESTO ICE");
        double valorAmentar = valor * 0.10;
        System.out.println("Valor de impuesto: " + valorAmentar);
        return valor + valorAmentar;
    }

}

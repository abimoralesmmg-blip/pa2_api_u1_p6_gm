package ude.edu.pa2.api.deber4;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoValorAgregadoIVA implements Impuesto {

    @Override
    public double aplicar(double valor) {
        System.out.println("APLICANDO IMPUESTO VALOR AGREGADOIVA");
        double valorAmentar = valor * 0.15;
        System.out.println("Valor de impuesto: " + valorAmentar);
        return valor + valorAmentar;
    }

}

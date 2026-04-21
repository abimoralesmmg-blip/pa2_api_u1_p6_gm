package ude.edu.pa2.api.deber2;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ConfiguracionContable {
    private double iva = 0.15;
    private double totalRecaudado = 0; 

    public double calcularPago(double precio) {
        double impuesto = precio * iva;
        totalRecaudado += (precio + impuesto);
        return precio + impuesto;
    }

    public double getTotalRecaudado() {
        return totalRecaudado;
    }
}
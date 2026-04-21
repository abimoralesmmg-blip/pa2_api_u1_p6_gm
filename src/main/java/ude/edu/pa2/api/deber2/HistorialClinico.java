package ude.edu.pa2.api.deber2;

import jakarta.enterprise.context.Dependent;

@Dependent
public class HistorialClinico {
    private int visitasPaciente = 0;

    public String registrarVisita(String paciente) {
        ++visitasPaciente;
        return "Paciente: " + paciente + " | Visita numero: " + visitasPaciente;
    }
}

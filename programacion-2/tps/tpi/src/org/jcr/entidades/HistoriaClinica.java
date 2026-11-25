package org.jcr.entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HistoriaClinica {
    private final String numeroHistoria;
    private final Paciente paciente;
    private final LocalDate fechaCreacion;
    private final List<String> diagnosticos = new ArrayList<>();
    private final List<String> tratamientos = new ArrayList<>();
    private final List<String> alergias = new ArrayList<>();

    HistoriaClinica(Paciente paciente) {
        this.paciente = Validaciones.noNulo(paciente, "paciente");
        this.fechaCreacion = LocalDate.now();
        this.numeroHistoria = "HC-" + paciente.getDni() + "-" + fechaCreacion.getYear();
    }

    public String getNumeroHistoria() {
        return numeroHistoria;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void agregarDiagnostico(String diagnostico) {
        if (esTextoUtil(diagnostico)) {
            diagnosticos.add(diagnostico);
        }
    }

    public void agregarTratamiento(String tratamiento) {
        if (esTextoUtil(tratamiento)) {
            tratamientos.add(tratamiento);
        }
    }

    public void agregarAlergia(String alergia) {
        if (esTextoUtil(alergia)) {
            alergias.add(alergia);
        }
    }

    public List<String> getDiagnosticos() {
        return Collections.unmodifiableList(diagnosticos);
    }

    public List<String> getTratamientos() {
        return Collections.unmodifiableList(tratamientos);
    }

    public List<String> getAlergias() {
        return Collections.unmodifiableList(alergias);
    }

    private static boolean esTextoUtil(String valor) {
        return valor != null && !valor.trim().isEmpty();
    }
}

package org.jcr.entidades;

import org.jcr.enums.EstadoCita;

import java.time.LocalDateTime;

public class Cita {
    private final Paciente paciente;
    private final Medico medico;
    private final Sala sala;
    private final LocalDateTime fechaHora;
    private final double costo;
    private EstadoCita estado;
    private String observaciones;

    public Cita(Paciente paciente, Medico medico, Sala sala,
                LocalDateTime fechaHora, double costo) {
        this.paciente = Validaciones.noNulo(paciente, "paciente");
        this.medico = Validaciones.noNulo(medico, "médico");
        this.sala = Validaciones.noNulo(sala, "sala");
        this.fechaHora = Validaciones.noNulo(fechaHora, "fecha/hora");
        this.costo = costo;
        this.estado = EstadoCita.PROGRAMADA;
        this.observaciones = "";
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public Sala getSala() {
        return sala;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public double getCosto() {
        return costo;
    }

    public EstadoCita getEstado() {
        return estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setEstado(EstadoCita estado) {
        this.estado = Validaciones.noNulo(estado, "estado");
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones == null ? "" : observaciones;
    }
}

package org.jcr.servicios;

import org.jcr.entidades.Cita;
import org.jcr.entidades.Medico;
import org.jcr.entidades.Paciente;
import org.jcr.entidades.Sala;
import org.jcr.excepciones.CitaException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CitaManager implements CitaService {

    private static final int HORAS_ENTRE_CITAS = 2;

    private final List<Cita> citas = new ArrayList<>();

    @Override
    public Cita programarCita(Paciente paciente, Medico medico, Sala sala,
                              LocalDateTime fechaHora, double costo) throws CitaException {
        validarCita(paciente, medico, sala, fechaHora, costo);

        Cita cita = new Cita(paciente, medico, sala, fechaHora, costo);
        citas.add(cita);
        paciente.addCita(cita);
        medico.addCita(cita);
        sala.addCita(cita);
        return cita;
    }

    @Override
    public List<Cita> getCitasPorPaciente(Paciente paciente) {
        List<Cita> resultado = new ArrayList<>();
        if (paciente == null) {
            return resultado;
        }
        for (Cita cita : citas) {
            if (cita.getPaciente().equals(paciente)) {
                resultado.add(cita);
            }
        }
        return resultado;
    }

    @Override
    public List<Cita> getCitasPorMedico(Medico medico) {
        List<Cita> resultado = new ArrayList<>();
        if (medico == null) {
            return resultado;
        }
        for (Cita cita : citas) {
            if (cita.getMedico().equals(medico)) {
                resultado.add(cita);
            }
        }
        return resultado;
    }

    @Override
    public List<Cita> getCitasPorSala(Sala sala) {
        List<Cita> resultado = new ArrayList<>();
        if (sala == null) {
            return resultado;
        }
        for (Cita cita : citas) {
            if (cita.getSala().equals(sala)) {
                resultado.add(cita);
            }
        }
        return resultado;
    }

    private void validarCita(Paciente paciente, Medico medico, Sala sala,
                             LocalDateTime fechaHora, double costo) throws CitaException {
        if (paciente == null || medico == null || sala == null) {
            throw new CitaException("Paciente, médico y sala son obligatorios");
        }
        if (fechaHora == null) {
            throw new CitaException("La fecha/hora de la cita es obligatoria");
        }
        if (fechaHora.isBefore(LocalDateTime.now())) {
            throw new CitaException("No se puede programar una cita en el pasado");
        }
        if (costo <= 0) {
            throw new CitaException("El costo debe ser mayor a cero");
        }
        if (medico.getEspecialidad() != sala.getDepartamento().getEspecialidad()) {
            throw new CitaException(
                    "La especialidad del médico no coincide con la del departamento de la sala");
        }
        if (!esMedicoDisponible(medico, fechaHora)) {
            throw new CitaException(
                    "El médico no está disponible: debe haber al menos "
                            + HORAS_ENTRE_CITAS + " horas entre citas");
        }
        if (!esSalaDisponible(sala, fechaHora)) {
            throw new CitaException(
                    "La sala no está disponible: debe haber al menos "
                            + HORAS_ENTRE_CITAS + " horas entre citas");
        }
    }

    private boolean esMedicoDisponible(Medico medico, LocalDateTime fechaHora) {
        return !haySolapamientoMedico(medico, fechaHora);
    }

    private boolean esSalaDisponible(Sala sala, LocalDateTime fechaHora) {
        return !haySolapamientoSala(sala, fechaHora);
    }

    private boolean haySolapamientoMedico(Medico medico, LocalDateTime fechaHora) {
        for (Cita existente : medico.getCitas()) {
            if (seSuperponen(existente.getFechaHora(), fechaHora)) {
                return true;
            }
        }
        return false;
    }

    private boolean haySolapamientoSala(Sala sala, LocalDateTime fechaHora) {
        for (Cita existente : sala.getCitas()) {
            if (seSuperponen(existente.getFechaHora(), fechaHora)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Hay solapamiento si la diferencia es estrictamente menor a HORAS_ENTRE_CITAS.
     * Exactamente 2 horas de diferencia se acepta.
     * solo salta si la diferencia es < 2 horas
     */
    private boolean seSuperponen(LocalDateTime a, LocalDateTime b) {
        LocalDateTime desde = b.minusHours(HORAS_ENTRE_CITAS);
        LocalDateTime hasta = b.plusHours(HORAS_ENTRE_CITAS);
        return a.isAfter(desde) && a.isBefore(hasta);
    }
}

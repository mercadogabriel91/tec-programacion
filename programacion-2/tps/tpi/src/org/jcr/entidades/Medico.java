package org.jcr.entidades;

import org.jcr.enums.EspecialidadMedica;
import org.jcr.enums.TipoSangre;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Medico extends Persona {
    private final Matricula matricula;
    private final EspecialidadMedica especialidad;
    private Departamento departamento;
    private final List<Cita> citas = new ArrayList<>();

    public Medico(String nombre, String apellido, String dni,
                  LocalDate fechaNacimiento, TipoSangre tipoSangre,
                  String numeroMatricula, EspecialidadMedica especialidad) {
        super(nombre, apellido, dni, fechaNacimiento, tipoSangre);
        this.especialidad = Validaciones.noNulo(especialidad, "especialidad");
        this.matricula = new Matricula(numeroMatricula);
    }

    public Matricula getMatricula() {
        return matricula;
    }

    public EspecialidadMedica getEspecialidad() {
        return especialidad;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        if (this.departamento != departamento) {
            if (departamento != null && departamento.getEspecialidad() != this.especialidad) {
                throw new IllegalArgumentException(
                        "El médico solo puede pertenecer a un departamento de su misma especialidad");
            }
            if (this.departamento != null) {
                this.departamento.removerMedicoInterno(this);
            }
            this.departamento = departamento;
            if (departamento != null) {
                departamento.agregarMedicoInterno(this);
            }
        }
    }

    public void addCita(Cita cita) {
        if (cita != null && !citas.contains(cita)) {
            citas.add(cita);
        }
    }

    public List<Cita> getCitas() {
        return Collections.unmodifiableList(citas);
    }
}

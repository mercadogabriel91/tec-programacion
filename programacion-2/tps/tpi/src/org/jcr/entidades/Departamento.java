package org.jcr.entidades;

import org.jcr.enums.EspecialidadMedica;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Departamento {
    private final String nombre;
    private final EspecialidadMedica especialidad;
    private Hospital hospital;
    private final List<Medico> medicos = new ArrayList<>();
    private final List<Sala> salas = new ArrayList<>();

    public Departamento(String nombre, EspecialidadMedica especialidad) {
        this.nombre = Validaciones.textoObligatorio(nombre, "nombre");
        this.especialidad = Validaciones.noNulo(especialidad, "especialidad");
    }

    public String getNombre() {
        return nombre;
    }

    public EspecialidadMedica getEspecialidad() {
        return especialidad;
    }

    public Hospital getHospital() {
        return hospital;
    }

    public void setHospital(Hospital hospital) {
        if (this.hospital != hospital) {
            if (this.hospital != null) {
                this.hospital.removerDepartamentoInterno(this);
            }
            this.hospital = hospital;
            if (hospital != null) {
                hospital.agregarDepartamentoInterno(this);
            }
        }
    }

    public void agregarMedico(Medico medico) {
        if (medico != null) {
            medico.setDepartamento(this);
        }
    }

    public Sala crearSala(String numero, String tipo) {
        Sala sala = new Sala(numero, tipo, this);
        salas.add(sala);
        return sala;
    }

    public List<Medico> getMedicos() {
        return Collections.unmodifiableList(medicos);
    }

    public List<Sala> getSalas() {
        return Collections.unmodifiableList(salas);
    }

    void agregarMedicoInterno(Medico medico) {
        if (medico != null && !medicos.contains(medico)) {
            medicos.add(medico);
        }
    }

    void removerMedicoInterno(Medico medico) {
        medicos.remove(medico);
    }
}

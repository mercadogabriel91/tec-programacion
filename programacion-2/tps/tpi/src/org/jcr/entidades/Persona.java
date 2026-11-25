package org.jcr.entidades;

import org.jcr.enums.TipoSangre;

import java.time.LocalDate;

public abstract class Persona {
    protected final String nombre;
    protected final String apellido;
    protected final String dni;
    protected final LocalDate fechaNacimiento;
    protected final TipoSangre tipoSangre;

    public Persona(String nombre, String apellido, String dni,
                   LocalDate fechaNacimiento, TipoSangre tipoSangre) {
        this.nombre = Validaciones.textoObligatorio(nombre, "nombre");
        this.apellido = Validaciones.textoObligatorio(apellido, "apellido");
        this.dni = validarDni(dni);
        this.fechaNacimiento = Validaciones.noNulo(fechaNacimiento, "fecha de nacimiento");
        this.tipoSangre = Validaciones.noNulo(tipoSangre, "tipo de sangre");
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public TipoSangre getTipoSangre() {
        return tipoSangre;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public int getEdad() {
        LocalDate hoy = LocalDate.now();
        int edad = hoy.getYear() - fechaNacimiento.getYear();
        LocalDate cumpleEsteAnio = fechaNacimiento.plusYears(edad);
        if (hoy.isBefore(cumpleEsteAnio)) {
            edad--;
        }
        return edad;
    }

    protected static String validarDni(String dni) {
        Validaciones.noNulo(dni, "DNI");
        if (dni.length() != 7 && dni.length() != 8) {
            throw new IllegalArgumentException("El DNI debe tener 7 u 8 dígitos");
        }
        if (!Validaciones.sonDigitos(dni)) {
            throw new IllegalArgumentException("El DNI solo puede contener dígitos");
        }
        return dni;
    }
}

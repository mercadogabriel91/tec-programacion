package org.jcr.entidades;

public class Matricula {
    private final String numero;

    public Matricula(String numero) {
        this.numero = validarNumero(numero);
    }

    public String getNumero() {
        return numero;
    }

    private static String validarNumero(String numero) {
        Validaciones.noNulo(numero, "número de matrícula");
        if (!numero.startsWith("MP-")) {
            throw new IllegalArgumentException("La matrícula debe comenzar con MP-");
        }
        String digitos = numero.substring(3);
        if (digitos.length() < 4 || digitos.length() > 6) {
            throw new IllegalArgumentException("La matrícula debe tener entre 4 y 6 dígitos después de MP-");
        }
        if (!Validaciones.sonDigitos(digitos)) {
            throw new IllegalArgumentException("La matrícula debe tener solo dígitos después de MP-");
        }
        return numero;
    }
}

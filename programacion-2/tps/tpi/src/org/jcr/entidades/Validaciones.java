package org.jcr.entidades;

/**
 * Utilidades de validación reutilizable
 */
public final class Validaciones {

    private Validaciones() {
    }

    public static String textoObligatorio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El campo " + campo + " no puede ser null, vacío o solo espacios");
        }
        return valor;
    }

    public static <T> T noNulo(T valor, String campo) {
        if (valor == null) {
            throw new IllegalArgumentException("El campo " + campo + " no puede ser null");
        }
        return valor;
    }

    public static boolean sonDigitos(String valor) {
        if (valor == null || valor.isEmpty()) {
            return false;
        }
        for (int i = 0; i < valor.length(); i++) {
            if (!Character.isDigit(valor.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}

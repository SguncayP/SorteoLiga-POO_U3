package unidad3;

/**
 * Excepción personalizada para validar las condiciones del sorteo de la liga.
 * Sigue el modelo de manejo de excepciones de la Unidad 3.
 */
public class SorteoException extends Exception {
    public SorteoException(String mensaje) {
        super(mensaje);
    }
}
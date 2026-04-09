package com.calculadora.Exxeption;


/**
 * Excepción personalizada para operaciones inválidas
 * dentro de la calculadora científica.
 *
 * Puede utilizarse cuando se quiera manejar errores
 * específicos de negocio, por ejemplo una operación
 * no permitida o un valor fuera de rango.
 *
 * @version 1.0
 */
public class OpreacionInvalidaException extends RuntimeException {

    private static final long serialVersionUID = 6561932678452142695L;

    /**
     * Construye una excepción con un mensaje descriptivo.
     *
     * @param mensaje texto explicando el error ocurrido
     */
    public OpreacionInvalidaException(String mensaje) {
        super(mensaje);
    }
}

package com.calculadora.Util;

/**
 * Clase utilitaria que almacena constantes usadas
 * en los cálculos aproximados de la calculadora.
 *
 * Estas constantes permiten controlar la precisión
 * y el número máximo de iteraciones en operaciones
 * como raíz cuadrada y exponencial.
 *
 * @version 1.0
 */
public final class ConstanteCalculadora {

    /**
     * Error máximo permitido entre aproximaciones consecutivas.
     *
     * Cuando la diferencia entre dos resultados es menor que este valor,
     * se considera que ya se alcanzó una precisión suficiente.
     */
    public static final double EPSILON = 0.000001;

    /**
     * Número máximo de iteraciones permitidas en métodos aproximados.
     *
     * Esto evita que un algoritmo iterativo se ejecute indefinidamente.
     */
    public static final int MAX_ITERACIONES = 100;

    /**
     * Constructor privado para evitar instancias de esta clase.
     */
    private ConstanteCalculadora() {
    }
}
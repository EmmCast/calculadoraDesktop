package com.calculadora.Model;

/**
 * Define las operaciones que debe ofrecer la calculadora científica.
 *
 * Esta interfaz separa el contrato de la implementación, permitiendo
 * que la lógica matemática pueda usarse desde distintas interfaces, por
 * ejemplo una aplicación de escritorio, una consola o incluso una API,
 * sin necesidad de modificar las operaciones.
 *
 * as operaciones incluidas son:
 * 
 *   Suma
 *   Resta
 *   Multiplicación
 *   División
 *   Raíz cuadrada
 *   Exponencial con base e
 * 
 * @version 1.0
 */
public interface CalculadoraCientifica {

    /**
     * Suma dos números reales.
     *
     * @param a primer número
     * @param b segundo número
     * @return resultado de a + b
     */
    double sumar(double a, double b);

    /**
     * Resta dos números reales.
     *
     * @param a minuendo
     * @param b sustraendo
     * @return resultado de a - b
     */
    double restar(double a, double b);

    /**
     * Multiplica dos números reales.
     *
     * @param a primer factor
     * @param b segundo factor
     * @return resultado de a * b
     */
    double multiplicar(double a, double b);

    /**
     * Divide dos números reales.
     *
     * @param a dividendo
     * @param b divisor
     * @return resultado de a / b
     * @throws IllegalArgumentException si el divisor es cero
     */
    double dividir(double a, double b);

    /**
     * Calcula una aproximación de la raíz cuadrada de un número real.
     *
     * @param numero valor al que se le desea calcular la raíz cuadrada
     * @return aproximación de la raíz cuadrada del número
     * @throws IllegalArgumentException si el número es negativo
     */
    double raizCuadrada(double numero);

    /**
     * Calcula una aproximación de e elevado a un exponente.
     *
     * @param exponente valor del exponente
     * @return aproximación de e^x
     */
    double exponencial(double exponente);
}
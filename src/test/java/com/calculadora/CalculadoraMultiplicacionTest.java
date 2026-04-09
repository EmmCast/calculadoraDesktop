package com.calculadora;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;

/**
 * Pruebas unitarias para la operación de multiplicación.
 *
 * @version 1.0
 */
class CalculadoraMultiplicacionTest {

    private CalculadoraCientifica calculadora;

    /**
     * Crea una nueva calculadora antes de cada prueba.
     */
    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    /**
     * Verifica la multiplicación de dos números positivos.
     */
    @Test
    void debeMultiplicarDosNumerosPositivos() {
        double resultado = calculadora.multiplicar(4.0, 3.0);
        assertEquals(12.0, resultado, 0.001);
    }

    /**
     * Verifica que cualquier número multiplicado por cero
     * dé como resultado cero.
     */
    @Test
    void debeMultiplicarPorCero() {
        double resultado = calculadora.multiplicar(8.0, 0.0);
        assertEquals(0.0, resultado, 0.001);
    }

    /**
     * Verifica la multiplicación entre un número positivo
     * y uno negativo.
     */
    @Test
    void debeMultiplicarPositivoPorNegativo() {
        double resultado = calculadora.multiplicar(5.0, -2.0);
        assertEquals(-10.0, resultado, 0.001);
    }
}
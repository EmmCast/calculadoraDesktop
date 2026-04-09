package com.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;

/**
 * Pruebas unitarias para la operación de resta.
 *
 * @version 1.0
 */
class CalculadoraRestaTest {

    private CalculadoraCientifica calculadora;

    /**
     * Prepara la calculadora antes de cada caso de prueba.
     */
    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    /**
     * Verifica la resta de dos números positivos.
     */
    @Test
    void debeRestarDosNumerosPositivos() {
        double resultado = calculadora.restar(8.0, 3.0);
        assertEquals(5.0, resultado, 0.001);
    }

    /**
     * Verifica la resta cuando el segundo número es negativo.
     */
    @Test
    void debeRestarNumeroNegativo() {
        double resultado = calculadora.restar(8.0, -2.0);
        assertEquals(10.0, resultado, 0.001);
    }
}
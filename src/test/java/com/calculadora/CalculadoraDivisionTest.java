package com.calculadora;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;

/**
 * Pruebas unitarias para la operación de división.
 *
 * @version 1.0
 */
class CalculadoraDivisionTest {

    private CalculadoraCientifica calculadora;

    /**
     * Inicializa la calculadora antes de ejecutar cada prueba.
     */
    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    /**
     * Verifica que la división entre dos números positivos
     * se realice correctamente.
     */
    @Test
    void debeDividirDosNumeros() {
        double resultado = calculadora.dividir(10.0, 2.0);
        assertEquals(5.0, resultado, 0.001);
    }

    /**
     * Verifica la división cuando el resultado es decimal.
     */
    @Test
    void debeDividirConResultadoDecimal() {
        double resultado = calculadora.dividir(7.0, 2.0);
        assertEquals(3.5, resultado, 0.001);
    }

    /**
     * Verifica que el sistema lance una excepción
     * cuando se intenta dividir entre cero.
     */
    @Test
    void debeLanzarExcepcionAlDividirEntreCero() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.dividir(8.0, 0.0));
    }
}
package com.calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;


/**
 * Pruebas unitarias para la operación de raíz cuadrada.
 *
 * Estas pruebas verifican que la aproximación implementada
 * produzca resultados correctos dentro del margen de error permitido.
 *
 * @version 1.0
 */
class CalculadoraRaizCuadradaTest {

    private CalculadoraCientifica calculadora;

    /**
     * Inicializa la calculadora antes de cada prueba.
     */
    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    /**
     * Verifica la raíz cuadrada exacta de un cuadrado perfecto.
     */
    @Test
    void debeCalcularRaizCuadradaDeNueve() {
        double resultado = calculadora.raizCuadrada(9.0);
        assertEquals(3.0, resultado, 0.001);
    }

    /**
     * Verifica la raíz cuadrada aproximada de un número no exacto.
     */
    @Test
    void debeCalcularRaizCuadradaDeDosConPrecision() {
        double resultado = calculadora.raizCuadrada(2.0);
        assertEquals(1.414, resultado, 0.001);
    }

    /**
     * Verifica que la raíz cuadrada de cero sea cero.
     */
    @Test
    void debeCalcularRaizCuadradaDeCero() {
        double resultado = calculadora.raizCuadrada(0.0);
        assertEquals(0.0, resultado, 0.001);
    }

    /**
     * Verifica que se lance una excepción si se intenta calcular
     * la raíz cuadrada de un número negativo.
     */
    @Test
    void debeLanzarExcepcionSiElNumeroEsNegativo() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.raizCuadrada(-4.0));
    }
}
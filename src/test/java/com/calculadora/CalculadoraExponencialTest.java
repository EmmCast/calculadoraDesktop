package com.calculadora;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;

/**
 * Pruebas unitarias para la operación exponencial con base e.
 *
 * Estas pruebas validan que la aproximación mediante serie de Taylor
 * ofrezca resultados correctos dentro del margen de precisión esperado.
 *
 * @version 1.0
 */
class CalculadoraExponencialTest {

    private CalculadoraCientifica calculadora;

    /**
     * Inicializa la calculadora antes de cada caso de prueba.
     */
    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    /**
     * Verifica que e elevado a cero sea 1.
     */
    @Test
    void debeCalcularExponencialDeCero() {
        double resultado = calculadora.exponencial(0.0);
        assertEquals(1.0, resultado, 0.001);
    }

    /**
     * Verifica una aproximación de e elevado a 1.
     */
    @Test
    void debeCalcularExponencialDeUno() {
        double resultado = calculadora.exponencial(1.0);
        assertEquals(2.718, resultado, 0.001);
    }

    /**
     * Verifica una aproximación de e elevado a -1.
     */
    @Test
    void debeCalcularExponencialDeMenosUno() {
        double resultado = calculadora.exponencial(-1.0);
        assertEquals(0.367, resultado, 0.001);
    }
}
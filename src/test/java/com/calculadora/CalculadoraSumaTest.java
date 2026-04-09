package com.calculadora;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;


/**
 * Pruebas unitarias para la operación de suma.
 *
 * Estas pruebas verifican que la calculadora realice correctamente
 * la suma de números reales en distintos escenarios.
 * 
 * @version 1.0
 */
class CalculadoraSumaTest {

    /**
     * Instancia de la calculadora utilizada en las pruebas.
     */
    private CalculadoraCientifica calculadora;

    /**
     * Inicializa la calculadora antes de cada prueba.
     *
     * Se crea una nueva instancia para asegurar que cada test
     * se ejecute de forma independiente.
     */
    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    /**
     * Verifica que la suma de dos números positivos sea correcta.
     */
    @Test
    void debeSumarDosNumerosPositivos() {
        double resultado = calculadora.sumar(2.0, 3.0);
        assertEquals(5.0, resultado, 0.001);
    }

    /**
     * Verifica la suma entre un número positivo y uno negativo.
     */
    @Test
    void debeSumarPositivoYNegativo() {
        double resultado = calculadora.sumar(7.0, -2.0);
        assertEquals(5.0, resultado, 0.001);
    }

    /**
     * Verifica que la suma de dos números negativos sea correcta.
     */
    @Test
    void debeSumarDosNumerosNegativos() {
        double resultado = calculadora.sumar(-4.0, -6.0);
        assertEquals(-10.0, resultado, 0.001);
    }
}
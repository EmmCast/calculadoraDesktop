package com.calculadora;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;


class CalculadoraRaizCuadradaTest {

    private CalculadoraCientifica calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    @Test
    void debeCalcularRaizCuadradaDeNueve() {
        double resultado = calculadora.raizCuadrada(9.0);
        assertEquals(3.0, resultado, 0.001);
    }

    @Test
    void debeCalcularRaizCuadradaDeDosConPrecision() {
        double resultado = calculadora.raizCuadrada(2.0);
        assertEquals(1.414, resultado, 0.001);
    }

    @Test
    void debeCalcularRaizCuadradaDeCero() {
        double resultado = calculadora.raizCuadrada(0.0);
        assertEquals(0.0, resultado, 0.001);
    }

    @Test
    void debeLanzarExcepcionSiElNumeroEsNegativo() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.raizCuadrada(-4.0));
    }
}
package com.calculadora;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;


class CalculadoraExponencialTest {

    private CalculadoraCientifica calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    @Test
    void debeCalcularExponencialDeCero() {
        double resultado = calculadora.exponencial(0.0);
        assertEquals(1.0, resultado, 0.001);
    }

    @Test
    void debeCalcularExponencialDeUno() {
        double resultado = calculadora.exponencial(1.0);
        assertEquals(2.718, resultado, 0.001);
    }

    @Test
    void debeCalcularExponencialDeMenosUno() {
        double resultado = calculadora.exponencial(-1.0);
        assertEquals(0.367, resultado, 0.001);
    }
}
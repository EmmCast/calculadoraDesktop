package com.calculadora;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;


class CalculadoraDivisionTest {

    private CalculadoraCientifica calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    @Test
    void debeDividirDosNumeros() {
        double resultado = calculadora.dividir(10.0, 2.0);
        assertEquals(5.0, resultado, 0.001);
    }

    @Test
    void debeDividirConResultadoDecimal() {
        double resultado = calculadora.dividir(7.0, 2.0);
        assertEquals(3.5, resultado, 0.001);
    }

    @Test
    void debeLanzarExcepcionCuandoSeDivideEntreCero() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.dividir(8.0, 0.0));
    }
}
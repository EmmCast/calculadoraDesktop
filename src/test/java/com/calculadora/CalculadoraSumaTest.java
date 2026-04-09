package com.calculadora;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;

public class CalculadoraSumaTest  {
	
    private CalculadoraCientifica calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCientificaImpl();
    }

    @Test
    void debeRestarDosNumerosPositivos() {
        double resultado = calculadora.restar(8.0, 3.0);
        assertEquals(5.0, resultado, 0.001);
    }

    @Test
    void debeRestarNumeroNegativo() {
        double resultado = calculadora.restar(8.0, -2.0);
        assertEquals(10.0, resultado, 0.001);
    }
}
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
    void debeSumarDosNumerosPositivos() {
        double resultado = calculadora.sumar(2.0, 3.0);
        assertEquals(5.0, resultado, 0.001);
    }
}
package com.calculadora.Model;

import com.calculadora.Util.ConstanteCalculadora;

public class CalculadoraCientificaImpl implements CalculadoraCientifica{

	public double sumar(double a, double b) {
		return a+b;
	}

	public double restar(double a, double b) {
		return a-b;
	}

	public double multiplicar(double a, double b) {
		return a*b;
	}

	public double dividir(double a, double b) {
		if(b == 0) {
			throw new IllegalArgumentException("No se puede dividir entre corep");
		}
		return a/b;
	}

    private double valorAbsoluto(double numero) {
        return numero < 0 ? -numero : numero;
    }
    
	public double raizCuadrada(double numero) {
		if (numero < 0) {
            throw new IllegalArgumentException("No se puede calcular la raíz cuadrada de un número negativo.");
        }

        if (numero == 0) {
            return 0;
        }

        double aproximacion = numero;

        for (int i = 0; i < ConstanteCalculadora.MAX_ITERACIONES; i++) {
            double nuevaAproximacion = dividir(
                    sumar(aproximacion, dividir(numero, aproximacion)),
                    2.0
            );

            if (valorAbsoluto(restar(nuevaAproximacion, aproximacion)) < ConstanteCalculadora.EPSILON) {
                return nuevaAproximacion;
            }

            aproximacion = nuevaAproximacion;
        }

        return aproximacion;
    }

    public double exponencial(double exponente) {
        double suma = 1.0;
        double termino = 1.0;

        for (int n = 1; n < 30; n++) {
            termino = dividir(multiplicar(termino, exponente), n);
            suma = sumar(suma, termino);

            if (valorAbsoluto(termino) < ConstanteCalculadora.EPSILON) {
                break;
            }
        }

        return suma;
    }

}

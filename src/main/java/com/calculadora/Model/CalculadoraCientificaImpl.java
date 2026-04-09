package com.calculadora.Model;

import com.calculadora.Util.ConstanteCalculadora;

/**
 * Implementación de la calculadora científica.
 *
 * Esta clase contiene la lógica matemática de la aplicación.
 * Las operaciones básicas se implementan de manera directa,
 * mientras que la raíz cuadrada y la exponencial se resuelven
 * mediante métodos aproximados, sin usar la librería Math.
 *
 * Esta decisión cumple con la restricción de la actividad,
 * que solicita utilizar únicamente operaciones básicas como
 * suma, resta, multiplicación y división para las funciones
 * más avanzadas.
 *
 * @version 1.0
 */
public class CalculadoraCientificaImpl implements CalculadoraCientifica {

    /**
     * {@inheritDoc}
     */
    @Override
    public double sumar(double a, double b) {
        return a + b;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double restar(double a, double b) {
        return a - b;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double multiplicar(double a, double b) {
        return a * b;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double dividir(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir entre cero.");
        }
        return a / b;
    }

    /**
     * Obtiene el valor absoluto de un número.
     *
     * Este método auxiliar se utiliza para comparar diferencias
     * entre aproximaciones sin depender de la librería Math.
     *
     * @param numero número del cual se desea obtener el valor absoluto
     * @return valor absoluto del número
     */
    private double valorAbsoluto(double numero) {
        return numero < 0 ? -numero : numero;
    }

    /**
     * {@inheritDoc}
     *
     * La raíz cuadrada se calcula usando el método de Newton-Raphson,
     * que es un procedimiento iterativo para aproximar raíces.
     *
     * La idea es comenzar con una aproximación inicial y mejorarla
     * repetidamente hasta que la diferencia entre dos iteraciones
     * consecutivas sea muy pequeña.
     *
     * La fórmula utilizada es:
     *
     * 
     * nuevaAproximacion = (aproximacion + numero / aproximacion) / 2
     * 
     *
     * Se eligió este método porque:
     * 
     *   No requiere la librería Math
     *   Solo usa suma, división y comparación
     *   Converge rápidamente para números positivos
     * 
     *
     * El proceso se detiene cuando la diferencia entre la aproximación
     * nueva y la anterior es menor que una tolerancia llamada EPSILON,
     * o cuando se alcanza el número máximo de iteraciones.
     */
    @Override
    public double raizCuadrada(double numero) {
        // No existe raíz cuadrada real para números negativos.
        if (numero < 0) {
            throw new IllegalArgumentException("No se puede calcular la raíz cuadrada de un número negativo.");
        }

        // La raíz cuadrada de 0 es 0.
        if (numero == 0) {
            return 0;
        }

        // Se toma como primera aproximación el mismo número.
        // Esto sirve como punto de partida para el método iterativo.
        double aproximacion = numero;

        // Se repite el proceso hasta alcanzar precisión suficiente
        // o hasta llegar al máximo de iteraciones permitidas.
        for (int i = 0; i < ConstanteCalculadora.MAX_ITERACIONES; i++) {

            // Aplicación directa de la fórmula de Newton-Raphson.
            double nuevaAproximacion = dividir(
                    sumar(aproximacion, dividir(numero, aproximacion)),
                    2.0
            );

            // Si la diferencia entre la nueva aproximación y la anterior
            // es muy pequeña, se considera que el resultado ya es suficientemente preciso.
            if (valorAbsoluto(restar(nuevaAproximacion, aproximacion)) < ConstanteCalculadora.EPSILON) {
                return nuevaAproximacion;
            }

            // La nueva aproximación pasa a ser la base de la siguiente iteración.
            aproximacion = nuevaAproximacion;
        }

        // Si no se alcanzó la precisión antes del límite,
        // se devuelve la última aproximación calculada.
        return aproximacion;
    }

    /**
     * {@inheritDoc}
     *
     * La función exponencial se calcula mediante una aproximación
     * usando la serie de Taylor de e^x:
     *
     * 
     * e^x = 1 + x + x^2/2! + x^3/3! + x^4/4! + ...
     * 
     *
     * Esta serie permite aproximar la función exponencial sumando
     * términos sucesivos cada vez más pequeños.
     *
     * Se eligió este método porque:
     * 
     *   No requiere la librería Math
     *   Solo usa suma, multiplicación y división
     *   Es una aproximación clásica y suficiente para la precisión pedida</li>
     * 
     *
     * El algoritmo comienza con el valor 1, que corresponde al primer
     * término de la serie, y luego genera cada término a partir del anterior
     * para no recalcular potencias y factoriales desde cero.
     */
    @Override
    public double exponencial(double exponente) {
        // La suma inicia en 1 porque el primer término de la serie de Taylor es 1.
        double suma = 1.0;

        // Este valor representa el término actual de la serie.
        // Al inicio también vale 1.
        double termino = 1.0;

        // Se generan términos sucesivos.
        // Se usa un límite fijo para evitar un ciclo infinito.
        for (int n = 1; n < 30; n++) {

            // Cada término nuevo se obtiene a partir del anterior:
            // termino = termino * exponente / n
            //
            // Esto equivale a construir:
            // x^n / n!
            // pero de manera incremental, sin usar potencia ni factorial explícitos.
            termino = dividir(multiplicar(termino, exponente), n);

            // Se suma el nuevo término al acumulado total.
            suma = sumar(suma, termino);

            // Si el término ya es extremadamente pequeño,
            // se considera que seguir sumando no cambia de forma significativa el resultado.
            if (valorAbsoluto(termino) < ConstanteCalculadora.EPSILON) {
                break;
            }
        }

        return suma;
    }
}
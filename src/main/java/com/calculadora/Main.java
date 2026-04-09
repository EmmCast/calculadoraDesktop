package com.calculadora;

import javax.swing.SwingUtilities;

import com.calculadora.Ui.CalculadoraFrame;

/**
 * Clase principal que inicia la aplicación de escritorio.
 *
 * Su única responsabilidad es lanzar la interfaz gráfica
 * en el hilo de eventos de Swing.

 * @version 1.0
 */
public class Main {

    /**
     * Punto de entrada de la aplicación.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculadoraFrame frame = new CalculadoraFrame();
            frame.setVisible(true);
        });
    }
}
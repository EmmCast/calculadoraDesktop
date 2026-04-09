package com.calculadora;

import javax.swing.SwingUtilities;

import com.calculadora.Ui.CalculadoraFrame;

public class Main {
    public static void main( String[] args ){
    	 SwingUtilities.invokeLater(() -> {
             CalculadoraFrame frame = new CalculadoraFrame();
             frame.setVisible(true);
         });
    }
}
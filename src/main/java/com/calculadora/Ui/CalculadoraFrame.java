package com.calculadora.Ui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.calculadora.Model.CalculadoraCientifica;
import com.calculadora.Model.CalculadoraCientificaImpl;

/**
 * Ventana principal de la calculadora científica.
 *
 * Esta clase representa la interfaz gráfica de la aplicación
 * de escritorio. Su función es recibir la entrada del usuario,
 * invocar la lógica de negocio de la calculadora y mostrar
 * el resultado en pantalla.
 *
 * La clase no realiza cálculos directamente; únicamente delega
 * las operaciones a la implementación de la calculadora,
 * manteniendo separada la interfaz de la lógica matemática.
 *
 * @version 1.0
 */
public class CalculadoraFrame extends JFrame {

    private static final long serialVersionUID = 8751078466073338067L;

    /**
     * Instancia de la lógica de la calculadora.
     */
    private final CalculadoraCientifica calculadora;

    /**
     * Campo de texto para el primer número.
     */
    private JTextField txtNumero1;

    /**
     * Campo de texto para el segundo número.
     */
    private JTextField txtNumero2;

    /**
     * Campo donde se muestra el resultado.
     */
    private JTextField txtResultado;

    /**
     * Constructor principal.
     *
     * <p>Inicializa la lógica de negocio y arma los componentes visuales.</p>
     */
    public CalculadoraFrame() {
        this.calculadora = new CalculadoraCientificaImpl();
        inicializarComponentes();
    }

    /**
     * Construye y organiza los componentes visuales de la ventana.
     *
     * Se crea el título, los campos de captura, el área de resultado
     * y los botones que ejecutan cada operación.
     */
    private void inicializarComponentes() {
        setTitle("Calculadora Científica");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitulo = new JLabel("Calculadora Científica", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(new GridLayout(3, 2, 10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        panelCentro.add(new JLabel("Número 1:"));
        txtNumero1 = new JTextField();
        panelCentro.add(txtNumero1);

        panelCentro.add(new JLabel("Número 2:"));
        txtNumero2 = new JTextField();
        panelCentro.add(txtNumero2);

        panelCentro.add(new JLabel("Resultado:"));
        txtResultado = new JTextField();
        txtResultado.setEditable(false);
        panelCentro.add(txtResultado);

        add(panelCentro, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(2, 3, 10, 10));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        JButton btnSumar = new JButton("Sumar");
        JButton btnRestar = new JButton("Restar");
        JButton btnMultiplicar = new JButton("Multiplicar");
        JButton btnDividir = new JButton("Dividir");
        JButton btnRaiz = new JButton("Raíz cuadrada");
        JButton btnExponencial = new JButton("e^x");

        panelBotones.add(btnSumar);
        panelBotones.add(btnRestar);
        panelBotones.add(btnMultiplicar);
        panelBotones.add(btnDividir);
        panelBotones.add(btnRaiz);
        panelBotones.add(btnExponencial);

        add(panelBotones, BorderLayout.SOUTH);

        // Cada botón delega la acción al método correspondiente.
        btnSumar.addActionListener(e -> ejecutarOperacionBinaria("sumar"));
        btnRestar.addActionListener(e -> ejecutarOperacionBinaria("restar"));
        btnMultiplicar.addActionListener(e -> ejecutarOperacionBinaria("multiplicar"));
        btnDividir.addActionListener(e -> ejecutarOperacionBinaria("dividir"));
        btnRaiz.addActionListener(e -> ejecutarOperacionUnaria("raiz"));
        btnExponencial.addActionListener(e -> ejecutarOperacionUnaria("exponencial"));
    }

    /**
     * Ejecuta operaciones que necesitan dos números.
     *
     * Este método se usa para suma, resta, multiplicación y división.
     *
     * @param operacion nombre de la operación a ejecutar
     */
    private void ejecutarOperacionBinaria(String operacion) {
        try {
            double numero1 = Double.parseDouble(txtNumero1.getText());
            double numero2 = Double.parseDouble(txtNumero2.getText());
            double resultado;

            switch (operacion) {
                case "sumar":
                    resultado = calculadora.sumar(numero1, numero2);
                    break;
                case "restar":
                    resultado = calculadora.restar(numero1, numero2);
                    break;
                case "multiplicar":
                    resultado = calculadora.multiplicar(numero1, numero2);
                    break;
                case "dividir":
                    resultado = calculadora.dividir(numero1, numero2);
                    break;
                default:
                    throw new IllegalArgumentException("Operación no válida.");
            }

            txtResultado.setText(String.valueOf(resultado));

        } catch (NumberFormatException ex) {
            mostrarError("Debes ingresar números válidos en ambos campos.");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    /**
     * Ejecuta operaciones que solo requieren un número.
     *
     * Este método se usa para raíz cuadrada y exponencial.
     *
     * @param operacion nombre de la operación a ejecutar
     */
    private void ejecutarOperacionUnaria(String operacion) {
        try {
            double numero1 = Double.parseDouble(txtNumero1.getText());
            double resultado;

            switch (operacion) {
                case "raiz":
                    resultado = calculadora.raizCuadrada(numero1);
                    break;
                case "exponencial":
                    resultado = calculadora.exponencial(numero1);
                    break;
                default:
                    throw new IllegalArgumentException("Operación no válida.");
            }

            txtResultado.setText(String.valueOf(resultado));

        } catch (NumberFormatException ex) {
            mostrarError("Debes ingresar un número válido en el campo Número 1.");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    /**
     * Muestra un cuadro de diálogo con un mensaje de error.
     *
     * @param mensaje texto a mostrar
     */
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
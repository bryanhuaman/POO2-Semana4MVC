package Semana04Ejericico1;

import javax.swing.*;
import java.awt.event.ActionListener;

public class Vista extends JFrame {

    //Interfaz grafica utilizando la libreria Swing
    //Creamos elementos visuales: textBox, button, label
    private JTextField txtNumero1 = new JTextField(10);
    private JTextField txtNumero2 = new JTextField(10);
    private JButton btnSumar = new JButton("Sumar");
    private JLabel lblResultado = new JLabel("Resultado: ");

    public Vista() {
        // Configuración de la ventana / formulario
        this.setTitle("Calculadora"); //Titulo de la ventana
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Tipo de ventana
        this.setSize(300, 200);


        // Panel principal
        JPanel panel = new JPanel();

        // Agregamos los componentes al panel
        panel.add(new JLabel("Numero 1:"));
        panel.add(txtNumero1);
        panel.add(new JLabel("Numero 2:"));
        panel.add(txtNumero2);
        panel.add(btnSumar);
        panel.add(lblResultado);

        // Agregamos el panel a la ventana / Formulario
        this.add(panel);
    }

    // Metodos para acceder a los valores ingresados en el formulario
    public int getNumero1() {
        return Integer.parseInt(txtNumero1.getText());
    }

    public int getNumero2() {
        return Integer.parseInt(txtNumero2.getText());
    }

    //Mostrar el resultado en el label
    public void setResultado(int resultado) {
        lblResultado.setText("Resultado: " + resultado);
    }

    //Permitir que el controlador pueda escuchar el evento del boton
    public void addCalcularListener(ActionListener listenForCalcularButton) {
        btnSumar.addActionListener(listenForCalcularButton);
    }

}

package Semana04Ejericico1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Controlador {

    private Vista vista;
    private Modelo modelo;

    public Controlador(Vista vista, Modelo modelo) {
        this.vista = vista;
        this.modelo = modelo;

        this.vista.addCalcularListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int num1 = vista.getNumero1();
                int num2 = vista.getNumero2();
                int resultado = modelo.sumar(num1, num2);
                vista.setResultado(resultado);
            }
        });
    }
}

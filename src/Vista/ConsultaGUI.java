package Vista;

import Controlador.ControladorMain;
import Modelo.Persona;

import javax.swing.*;

public class ConsultaGUI extends JFrame {

    public ConsultaGUI(ControladorMain miControlador){
        setTitle("Resultado IMC");
        setSize(300, 280);
        setLayout(null);

        Persona miPersona = miControlador.obtenerDatosPer();

        if (miPersona != null){
            add(new JLabel("Nombre: " + miPersona.getNombre())).setBounds(20, 20, 250, 25);
            add(new JLabel("Edad: " + miPersona.getEdad())).setBounds(20, 55, 250, 25);
            add(new JLabel("Peso: " + miPersona.getPeso())).setBounds(20, 90, 250, 25);
            add(new JLabel("Altura: " + miPersona.getAltura())).setBounds(20, 125, 250, 25);
            add(new JLabel("IMC: " + miPersona.calcularIMC())).setBounds(20, 160, 250, 25);
            add(new JLabel("Estado: " + miPersona.clasificarIMC())).setBounds(20, 195, 250, 25);
        }else {
            add(new JLabel("Aún no hay datos guardados")).setBounds(20, 20, 250, 25);
        }

        setVisible(true);
    }

}

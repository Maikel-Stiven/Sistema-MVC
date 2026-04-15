package Vista;

import javax.swing.*;

public class AcercaGUI  extends JFrame {

    public AcercaGUI(){
        setTitle("Acerca de");
        setSize(350, 250);
        setLayout(null);

        add(new JLabel("Nombre: Maikel Stiven Guamán")). setBounds(20, 20, 300, 25);
        add(new JLabel("Versión: 1.0")).setBounds(20, 55, 300, 25);
        add(new JLabel("Fecha: 2026-04-12")).setBounds(20, 90, 300, 25);
        add(new JLabel("APP CÁLCULO IMC")).setBounds(20, 125, 300, 25);
        setVisible(true);
    }
}

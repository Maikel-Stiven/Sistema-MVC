package Vista;

import javax.swing.*;
import Controlador.ControladorMain;

public class FormularioGUI extends JFrame {

    private JTextField txtNombre, txtPeso, txtAltura, txtEdad;
    private ControladorMain miControlador;

    public FormularioGUI(ControladorMain miControlador) {
        this.miControlador = miControlador;

        setTitle("Formulario IMC");
        setSize(300, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblNombre = new JLabel("Nombre");lblNombre.setBounds(20, 20, 80, 25);
        JLabel lblPeso = new JLabel("Peso");lblPeso.setBounds(20, 60, 80, 25);
        JLabel lblAltura = new JLabel("Altura");lblAltura.setBounds(20, 100, 80, 25);
        JLabel lblEdad = new JLabel("Edad");lblEdad.setBounds(20, 140, 80, 25);

        txtNombre = new JTextField();txtNombre.setBounds(100, 20, 150, 25);
        txtPeso = new JTextField();txtPeso.setBounds(100, 60, 150, 25);
        txtAltura = new JTextField();txtAltura.setBounds(100, 100, 150, 25);
        txtEdad = new JTextField();txtEdad.setBounds(100, 140, 150, 25);

        JButton btnCalcular = new JButton("Calcular");btnCalcular.setBounds(80, 180, 120, 30);

        JButton verDatos = new JButton("Ver Datos");verDatos.setBounds(80, 220, 120, 30);

        JButton acerca = new JButton("Acerca de");acerca.setBounds(80, 260, 120, 30);

        add(lblNombre);
        add(txtNombre);
        add(lblPeso);
        add(txtPeso);
        add(lblAltura);
        add(txtAltura);
        add(lblEdad);
        add(txtEdad);

        add(btnCalcular);
        add(verDatos);
        add(acerca);

        btnCalcular.addActionListener(e -> guardarDatos());
        verDatos.addActionListener(e -> new ConsultaGUI(miControlador));
        acerca.addActionListener(e -> new AcercaGUI());

        setVisible(true);
    }

    private void guardarDatos() {

        try {

            String nombre = txtNombre.getText().trim();
            double peso = Double.parseDouble(txtPeso.getText().trim());
            double altura = Double.parseDouble(txtAltura.getText().trim());
            int edad = Integer.parseInt(txtEdad.getText().trim());

            if (peso <= 0 || altura <=0 || edad <=0){
                JOptionPane.showMessageDialog(this, "El peso, la altura y la edad deben ser mayores a 0");
                return;
            }

            if (nombre.isEmpty()){
                JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío");
                return;
            }

            miControlador.registrarDatosPer(nombre, edad, peso, altura);

            JOptionPane.showMessageDialog(this, "Datos guardados correctamente");
        } catch (NumberFormatException e) {

           JOptionPane.showMessageDialog(null, "Ingresa valores numéricos válidos");

        }
    }
}

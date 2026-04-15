package Main;

import Controlador.ControladorMain;
import Vista.FormularioGUI;

public class Main {
    public static void main(String[] args) {

        ControladorMain miControlador = new ControladorMain();
       new FormularioGUI(miControlador);
    }
}
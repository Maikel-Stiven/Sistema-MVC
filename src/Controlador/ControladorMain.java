package Controlador;

import Modelo.Persona;
import DAO.PersonaDAO;

public class ControladorMain {

    private PersonaDAO personaDAO;

    public ControladorMain() {
        this.personaDAO = new PersonaDAO();
    }

    public void registrarDatosPer(String nombre, int edad, double peso,double altura ){
        Persona miPersona = new Persona(nombre, peso, altura, edad);
        personaDAO.guardar(miPersona);
    }

    public Persona obtenerDatosPer(){
        return personaDAO.obtenerPer();
    }
}
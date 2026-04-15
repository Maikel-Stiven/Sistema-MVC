package DAO;

import Modelo.Persona;

public class PersonaDAO {

    private Persona miPersona;

    public void guardar(Persona miPersona) {
        this.miPersona = miPersona;
    }

    public Persona obtenerPer() {
        return miPersona;
    }
}

package Modelo;

public class Persona {

    private String nombre;
    private double peso;
    private double altura;
    private int edad;

    public Persona(String Nombre, double Peso, double Altura, int Edad) {
        this.nombre = Nombre;
        this.peso = Peso;
        this.altura = Altura;
        this.edad = Edad;
    }

    public double calcularIMC(){

        return peso/(altura*altura);
    }

    public String clasificarIMC(){
        double IMC = calcularIMC();

        if (IMC < 18.5) return "Peso bajo";
        else if (IMC >= 18.5 && IMC < 25.0) return "Peso normal";
        else if (IMC >= 25.0 && IMC < 30.0) return "Sobrepeso";
        else return "Obesidad";
    }

    public String getNombre() {return nombre;}
    public double getPeso() {return peso;}
    public double getAltura() {return altura;}
    public int getEdad() {return edad;}
}

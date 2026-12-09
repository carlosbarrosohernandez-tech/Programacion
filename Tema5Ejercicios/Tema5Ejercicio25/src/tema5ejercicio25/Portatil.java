/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio25;

/**
 *
 * @author carlo
 */
public class Portatil extends Ordenador{
    
    //Atributos propios del portatil
    private String marca;
    private double tamanoPantalla;
    private double peso;
    
    //Constructor por defecto, llama al del padre con super()
    public Portatil () {
        super();
        marca = "";
        tamanoPantalla = 0;
        peso = 0;
        
    }
    
    //Constructor con todos los datos: los del padre van a super(...) y los suyos se guardan aqui
    public Portatil(int ra, int dis, String pro, String gra, double pre, String mar, double tama, double pes) {
        super(ra, dis, pro, gra, pre);
        marca = mar;
        tamanoPantalla = tama;
        peso = pes;
    }

    //Getters y setters de sus atributos (los del padre los hereda)
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getTamanoPantalla() {
        return tamanoPantalla;
    }

    public void setTamanoPantalla(double tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    //Muestra los datos del padre con super.mostrarDatos() y luego los suyos
    @Override
    public void mostrarDatos() {
        System.out.println("--Datos portatil--");
        super.mostrarDatos();
        System.out.println("Marca: " + marca);
        System.out.println("Tamanño pantalla: " + tamanoPantalla);
        System.out.println("Peso: " + peso);
    }
    
    
    //Devuelve los datos en un texto, incluidos los del padre
    @Override
    public String toString() {
        return "Datos portatil {" + super.toString() + " Marca: " + marca + ", tamaño pantalla; " + tamanoPantalla + ", peso: " + peso + "}";
    }
    
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema5ejercicio25;

/**
 *
 * @author carlo
 */
public class Ordenador {

    //Atributos comunes de todos los ordenadores
    private int ram;
    private int disco;
    private String procesador;
    private String grafica;
    private double precio;

    //Constructor por defecto
    public Ordenador() {
        ram = 0;
        disco = 0;
        procesador = "";
        grafica = "";
        precio = 0;
    }

    //Constructor que recibe los valores de los atributos
    public Ordenador(int ra, int dis, String pro, String gra, double pre) {
        ram = ra;
        disco = dis;
        procesador = pro;
        grafica = gra;
        precio = pre;
    }

    //Getters y setters
    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getDisco() {
        return disco;
    }

    public void setDisco(int disco) {
        this.disco = disco;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String getGrafica() {
        return grafica;
    }

    public void setGrafica(String grafica) {
        this.grafica = grafica;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    //Muestra los datos comunes
    public void mostrarDatos() {
        System.out.println("--Mostrar Datos--");
        System.out.println("Ram: " + ram);
        System.out.println("Disco: " + disco);
        System.out.println("Procesador: " + procesador);
        System.out.println("Grafica: " + grafica);
        System.out.println("Precio: " + precio + " euros");
    }

    //Devuelve los datos en un texto
    @Override
    public String toString() {
        return "Ordenador: {" + "Ram: " + ram + ", disco: " + disco + ", procesador: " + procesador + ", grafica: " + grafica + ", precio: " + precio + " euros}";
    }

}

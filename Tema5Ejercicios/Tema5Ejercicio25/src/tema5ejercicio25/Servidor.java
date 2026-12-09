/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio25;

/**
 *
 * @author carlo
 */
public class Servidor extends Ordenador {

    //Atributos propios del servidor
    private double tamanoMonitor;
    private String teclado;
    private String raton;

    //Constructor por defecto, llama al del padre con super()
    public Servidor() {
        super();
        tamanoMonitor = 0;
        teclado = "";
        raton = "";
    }

    //Constructor con todos los datos: los del padre van a super(...) y los suyos se guardan aqui
    public Servidor(int ra, int dis, String pro, String gra, double pre, double tam, String tec, String rat) {
        super(ra, dis, pro, gra, pre);
        tamanoMonitor = tam;
        teclado = tec;
        raton = rat;
    }

    //Getters y setters de sus atributos (los del padre los hereda)
    public double getTamanoMonitor() {
        return tamanoMonitor;
    }

    public void setTamanoMonitor(double tamanoMonitor) {
        this.tamanoMonitor = tamanoMonitor;
    }

    public String getTeclado() {
        return teclado;
    }

    public void setTeclado(String teclado) {
        this.teclado = teclado;
    }

    public String getRaton() {
        return raton;
    }

    public void setRaton(String raton) {
        this.raton = raton;
    }
    
    //Muestra los datos del padre con super.mostrarDatos() y luego los suyos
    @Override
    public void mostrarDatos() {
        System.out.println("--Datos servidor--");
        super.mostrarDatos();
        System.out.println("Tamaño monitor: " + tamanoMonitor);
        System.out.println("Teclado: " + teclado);
        System.out.println("Raton: " + raton);
    }
    
    
    //Devuelve los datos en un texto, incluidos los del padre
    @Override
    public String toString() {
        return "Datos servidor {" + super.toString() + "Tamaño nonitor: " + tamanoMonitor + ", Teclado: " + teclado + ", Raton: " + raton + "}";
    }

}

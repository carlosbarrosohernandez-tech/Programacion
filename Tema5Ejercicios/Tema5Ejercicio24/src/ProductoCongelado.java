/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carlo
 */
public class ProductoCongelado extends Producto {

    //Atributos propios del producto congelado
    private double temperatura;

    //Constructor por defecto, llama al del padre con super()
    public ProductoCongelado() {
        super();
        temperatura = 0;
    }

    //Constructor con todos los datos: los del padre van a super(...) y los suyos se guardan aqui
    public ProductoCongelado(String cad, int lote, double temp) {
        super(cad, lote);
        temperatura = temp;
    }

    //Getters y setters de sus atributos (los del padre los hereda)
    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    //Muestra los datos del padre con super.mostrarDatos() y luego los suyos
    @Override
    public void mostrarDatos() {
        System.out.println("---Productos congelados---");
        super.mostrarDatos();
        System.out.println("teperatura: " + temperatura);
    }

    //Devuelve los datos en un texto, incluidos los del padre
    @Override
    public String toString() {
        return "Producto Congelado{" + super.toString() + ", temperatura: " + temperatura + " grados";
    }

}

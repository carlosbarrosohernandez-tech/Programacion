/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carlo
 */
public class Producto {

    //Atributos comunes de todos los productos
    private String fechaCaducidad;
    private int numeroLote;

    //Constructor por defecto
    public Producto() {
        fechaCaducidad = "";
        numeroLote = 0;
    }
    
    //Constructor que recibe los valores de los atributos
    public Producto(String fechCad, int numLot) {
        fechaCaducidad = fechCad;
        numeroLote = numLot;
    }
    
    //Getters y setters
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }
    
    public void setFechaCaducidad(String fc) {
        fechaCaducidad = fc;
    }
    
    public int getNumeroLote() {
        return numeroLote;
    }
    
    public void setNumeroLote(int num) {
        numeroLote = num;
    }
    
    //Muestra los datos comunes
    public void mostrarDatos() {
        System.out.println("fecha caducidad: " + fechaCaducidad);
        System.out.println("numero de lote: " + numeroLote);
    }
    
    //Devuelve los datos en un texto
    @Override
    public String toString() {
        return "Fecha de caducidad: " + fechaCaducidad + "" + "Numero de lote: " + numeroLote;
    }

}

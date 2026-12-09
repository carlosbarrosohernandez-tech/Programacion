/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio12;

/**
 *
 * @author carlo
 */
public class Triangulo {

    // atributos privados, double porque los catetos pueden tener decimales
    private double cateto1;
    private double cateto2;

    // constructor: recibe los dos catetos y los guarda
    Triangulo(double c1, double c2) {
        cateto1 = c1;
        cateto2 = c2;
    }

    // devuelve el primer cateto
    public double getCateto1() {
        return cateto1;
    }

    // devuelve el segundo cateto
    public double getCateto2() {
        return cateto2;
    }

}

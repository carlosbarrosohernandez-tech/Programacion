/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio12;

import java.util.Scanner;

/**
 *
 * @author carlo
 */
public class Test {

    // pide la longitud de un cateto, le paso el numero de cateto para el mensaje
    public static double pedirCateto(int numCateto) {
        double cateto;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce la longitud del cateto " + numCateto + ": ");
        cateto = entrada.nextDouble();
        return cateto;
    }

    // recibe el triangulo y calcula la hipotenusa con pitagoras: raiz de (c1^2 + c2^2)
    public static double calcularHipotenusa(Triangulo t) {
        double hipotenusa;
        hipotenusa = Math.sqrt(Math.pow(t.getCateto1(), 2) + Math.pow(t.getCateto2(), 2));
        return hipotenusa;
    }

    // muestra los catetos y la hipotenusa
    public static void mostrarResultados(Triangulo t, double hipotenusa) {
        System.out.println("Cateto 1: " + t.getCateto1());
        System.out.println("Cateto 2: " + t.getCateto2());
        System.out.println("La hipotenusa mide: " + hipotenusa);
    }

    public static void main(String[] args) {
        double c1, c2, hipotenusa;

        // pido los catetos al usuario
        c1 = pedirCateto(1);
        c2 = pedirCateto(2);

        // se los paso al constructor
        Triangulo triangulo = new Triangulo(c1, c2);

        // calculo la hipotenusa y muestro los resultados
        hipotenusa = calcularHipotenusa(triangulo);
        mostrarResultados(triangulo, hipotenusa);
    }

}

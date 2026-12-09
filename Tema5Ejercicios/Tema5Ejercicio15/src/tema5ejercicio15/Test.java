/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio15;

/**
 *
 * @author carlo
 */
public class Test {

    public static void main(String[] args) {

        // creo las tres direcciones
        Direccion direccion1 = new Direccion("Calle del Sol", 12, "2B", "Plasencia");
        Direccion direccion2 = new Direccion("Avenida de Espana", 45, "1A", "Caceres");
        Direccion direccion3 = new Direccion("Calle Mayor", 3, "Bajo", "Madrid");

        // creo los tres empleados y a cada uno le paso una direccion
        Empleado empleado1 = new Empleado("Juan", 1500, direccion1);
        Empleado empleado2 = new Empleado("Maria", 1800, direccion2);
        Empleado empleado3 = new Empleado("Pedro", 1300, direccion3);

        // muestro los datos de cada empleado
        System.out.println("EMPLEADO 1:");
        empleado1.mostrarDatos();
        System.out.println("EMPLEADO 2:");
        empleado2.mostrarDatos();
        System.out.println("EMPLEADO 3:");
        empleado3.mostrarDatos();
    }

}

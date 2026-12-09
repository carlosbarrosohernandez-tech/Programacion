/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio15;

/**
 *
 * @author carlo
 */
public class Empleado {

    // atributos privados del empleado
    private String nombre;
    private int salario;
    private Direccion direccion; // atributo que es un objeto de otra clase

    // constructor: recibe el nombre, el salario y un objeto Direccion
    Empleado(String n, int s, Direccion d) {
        nombre = n;
        salario = s;
        direccion = d;
    }

    // setters: cambian el valor de cada atributo
    public void setNombre(String n) {
        nombre = n;
    }

    public void setSalario(int s) {
        salario = s;
    }

    public void setDireccion(Direccion d) {
        direccion = d;
    }

    // getters: devuelven el valor de cada atributo
    public String getNombre() {
        return nombre;
    }

    public int getSalario() {
        return salario;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    // muestra todos los datos del empleado
    // para la direccion llamo al mostrarDatos de la clase Direccion
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario: " + salario);
        System.out.println("Direccion:");
        direccion.mostrarDatos();
    }

    // devuelve los datos del objeto en un texto, se usa al hacer System.out.println(objeto)
    // al sumar direccion se usa automaticamente el toString de Direccion
    @Override
    public String toString() {
        return "Empleado{nombre=" + nombre + ", salario=" + salario + ", direccion=" + direccion + "}";
    }

}

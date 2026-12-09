/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio15;

/**
 *
 * @author carlo
 */
public class Direccion {

    // atributos privados de la direccion
    private String calle;
    private int numero;
    private String piso;
    private String ciudad;

    // constructor: recibe todos los datos de la direccion
    Direccion(String c, int n, String p, String ciu) {
        calle = c;
        numero = n;
        piso = p;
        ciudad = ciu;
    }

    // setters: cambian el valor de cada atributo
    public void setCalle(String c) {
        calle = c;
    }

    public void setNumero(int n) {
        numero = n;
    }

    public void setPiso(String p) {
        piso = p;
    }

    public void setCiudad(String ciu) {
        ciudad = ciu;
    }

    // getters: devuelven el valor de cada atributo
    public String getCalle() {
        return calle;
    }

    public int getNumero() {
        return numero;
    }

    public String getPiso() {
        return piso;
    }

    public String getCiudad() {
        return ciudad;
    }

    // muestra todos los datos de la direccion, con sangria porque va dentro de los datos del empleado
    public void mostrarDatos() {
        System.out.println("    Calle: " + calle);
        System.out.println("    Numero: " + numero);
        System.out.println("    Piso: " + piso);
        System.out.println("    Ciudad: " + ciudad);
    }

    // devuelve los datos del objeto en un texto, se usa al hacer System.out.println(objeto)
    @Override
    public String toString() {
        return "Direccion{calle=" + calle + ", numero=" + numero + ", piso=" + piso + ", ciudad=" + ciudad + "}";
    }

}

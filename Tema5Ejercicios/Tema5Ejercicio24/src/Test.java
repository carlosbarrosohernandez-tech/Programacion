/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carlo
 */
public class Test {

    public static void main(String[] args) {
        //Creamos un objeto de cada tipo con el constructor que recibe los datos
        ProductoFresco fresco = new ProductoFresco("10/12/2026", 1001, "01/12/2026", "Espana");
        ProductoRefrigerado refrigerado = new ProductoRefrigerado("20/12/2026", 2002, "AESAN-4589");
        ProductoCongelado congelado = new ProductoCongelado("01/06/2027", 3003, -18);

        //Mostramos los datos de cada uno
        fresco.mostrarDatos();
        refrigerado.mostrarDatos();
        congelado.mostrarDatos();
    }

}

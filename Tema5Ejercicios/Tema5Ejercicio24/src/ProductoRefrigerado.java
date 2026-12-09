/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carlo
 */
public class ProductoRefrigerado extends Producto {

    //Atributos propios del producto refrigerado
    private String codigoOrganismo;

    //Constructor por defecto, llama al del padre con super()
    public ProductoRefrigerado() {
        super();
        codigoOrganismo = "";
    }

    //Constructor con todos los datos: los del padre van a super(...) y los suyos se guardan aqui
    public ProductoRefrigerado(String cad, int lote, String cod) {
        super(cad, lote);
        codigoOrganismo = cod;

    }

    //Getters y setters de sus atributos (los del padre los hereda)
    public String getCodigoOrganismo() {
        return codigoOrganismo;
    }

    public void setCodigoOrganismo(String co) {
        codigoOrganismo = co;
    }

    //Muestra los datos del padre con super.mostrarDatos() y luego los suyos
    @Override
    public void mostrarDatos() {
        System.out.println("---Producto Refrigerado---");
        super.mostrarDatos();
        System.out.println("Codigo de organismo: " + codigoOrganismo);
    }

    //Devuelve los datos en un texto, incluidos los del padre
    @Override
    public String toString() {
        return "ProductoRefrigerado{" + super.toString() + ", Codigo de organismo: " + codigoOrganismo + "}";
    }

}

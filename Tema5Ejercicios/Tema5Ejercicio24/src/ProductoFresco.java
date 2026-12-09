/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carlo
 */
public class ProductoFresco extends Producto {

    //Atributos propios del producto fresco
    private String fechaEnvasado;
    private String paisOrigen;

    //Constructor por defecto, llama al del padre con super()
    public ProductoFresco() {
        super();
        fechaEnvasado = "";
        paisOrigen = "";
    }

    //Constructor con todos los datos: los del padre van a super(...) y los suyos se guardan aqui
    public ProductoFresco(String cad, int lote, String env, String pais) {
        super(cad, lote);
        fechaEnvasado = env;
        paisOrigen = pais;
    }

    //Getters y setters de sus atributos (los del padre los hereda)
    public String getFechaEnvasado() {
        return fechaEnvasado;

    }

    public void setFechaEnvasado(String fe) {
        fechaEnvasado = fe;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String po) {
        paisOrigen = po;
    }

    //Muestra los datos del padre con super.mostrarDatos() y luego los suyos
    @Override
    public void mostrarDatos() {
        System.out.println("---Producto fresco---");
        super.mostrarDatos();
        System.out.println("Fecha de envasado: " + fechaEnvasado);
        System.out.println("Pais de origen: " + paisOrigen);
    }
    
    //Devuelve los datos en un texto, incluidos los del padre
    @Override
    public String toString() {
        return "Producto fresco {" + super.toString() + ", Fecha de envasado: " + fechaEnvasado + ", pais de origen: " + paisOrigen + "}";
    }

}

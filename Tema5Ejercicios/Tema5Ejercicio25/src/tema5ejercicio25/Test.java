/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tema5ejercicio25;

import java.util.Scanner;

/**
 *
 * @author carlo
 */
public class Test {

    //Mostramos la lista de procesadores
    public static void mostrarProcesadores() {
        System.out.println("Elige el procesador:");
        System.out.println("1. Intel Core i5");
        System.out.println("2. Intel Core i7");
        System.out.println("3. AMD Ryzen 5");
        System.out.println("4. AMD Ryzen 7");
    }

    //Pedimos el disco hasta que sea multiplo de 5
    public static int pedirDisco() {
        int num;
        boolean validarDisco;
        Scanner entrada = new Scanner(System.in);
        do {
            System.out.println("Introduce la capacidad del disco (GB, multiplo de 5): ");
            num = entrada.nextInt();
            validarDisco = num % 5 == 0;
            if (!validarDisco) {
                System.out.println("Tiene que ser multiplo de 5...");
            }
        } while (!validarDisco);
        return num;
    }

    //Pedimos la opcion hasta que sea valida y devolvemos el procesador elegido
    public static String pedirProcesador() {
        int opcion;
        boolean validarOpcion;
        String procesador = "";
        Scanner entrada = new Scanner(System.in);
        do {
            mostrarProcesadores();
            opcion = entrada.nextInt();
            validarOpcion = opcion >= 1 && opcion <= 4;
            if (!validarOpcion) {
                System.out.println("Opcion incorrecta...");
            }
        } while (!validarOpcion);

        switch (opcion) {
            case 1:
                procesador = "Intel Core i5";
                break;
            case 2:
                procesador = "Intel Core i7";
                break;
            case 3:
                procesador = "AMD Ryzen 5";
                break;
            case 4:
                procesador = "AMD Ryzen 7";
                break;
        }
        return procesador;
    }

    //Pedimos el precio hasta que sea mayor que 0
    public static double pedirPrecio() {
        double num;
        boolean validarPrecio;
        Scanner entrada = new Scanner(System.in);
        do {
            System.out.println("Introduce el precio: ");
            num = entrada.nextDouble();
            validarPrecio = num > 0;
            if (!validarPrecio) {
                System.out.println("El precio tiene que ser mayor que 0...");
            }
        } while (!validarPrecio);
        return num;
    }

    //Pedimos el tamaño del monitor hasta que sea mayor que 14
    public static double pedirMonitor() {
        double num;
        boolean validarMonitor;
        Scanner entrada = new Scanner(System.in);
        do {
            System.out.println("Introduce el tamano del monitor (pulgadas): ");
            num = entrada.nextDouble();
            validarMonitor = num > 14;
            if (!validarMonitor) {
                System.out.println("El monitor tiene que ser mayor de 14 pulgadas...");
            }
        } while (!validarMonitor);
        return num;
    }

    //Pedimos la RAM
    public static int pedirRam() {
        int num;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce la cantidad de RAM (GB): ");
        num = entrada.nextInt();
        return num;
    }

    //Pedimos la grafica
    public static String pedirGrafica() {
        String texto;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el modelo de la grafica: ");
        texto = entrada.nextLine();
        return texto;
    }

    //Pedimos el teclado
    public static String pedirTeclado() {
        String texto;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el modelo del teclado: ");
        texto = entrada.nextLine();
        return texto;
    }

    //Pedimos el raton
    public static String pedirRaton() {
        String texto;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el modelo del raton: ");
        texto = entrada.nextLine();
        return texto;
    }

    //Pedimos la marca del portatil
    public static String pedirMarca() {
        String texto;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce la marca: ");
        texto = entrada.nextLine();
        return texto;
    }

    //Pedimos el tamaño de la pantalla del portatil
    public static double pedirPantalla() {
        double num;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el tamano de la pantalla (pulgadas): ");
        num = entrada.nextDouble();
        return num;
    }

    //Pedimos el peso del portatil
    public static double pedirPeso() {
        double num;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el peso (kg): ");
        num = entrada.nextDouble();
        return num;
    }

    public static void main(String[] args) {
        //Creamos 2 servidores y 2 portatiles con el constructor que recibe los datos
        System.out.println("---Servidor 1---");
        Servidor s1 = new Servidor(pedirRam(), pedirDisco(), pedirProcesador(), pedirGrafica(),
                pedirPrecio(), pedirMonitor(), pedirTeclado(), pedirRaton());

        System.out.println("---Servidor 2---");
        Servidor s2 = new Servidor(pedirRam(), pedirDisco(), pedirProcesador(), pedirGrafica(),
                pedirPrecio(), pedirMonitor(), pedirTeclado(), pedirRaton());

        System.out.println("---Portatil 1---");
        Portatil p1 = new Portatil(pedirRam(), pedirDisco(), pedirProcesador(), pedirGrafica(),
                pedirPrecio(), pedirMarca(), pedirPantalla(), pedirPeso());

        System.out.println("---Portatil 2---");
        Portatil p2 = new Portatil(pedirRam(), pedirDisco(), pedirProcesador(), pedirGrafica(),
                pedirPrecio(), pedirMarca(), pedirPantalla(), pedirPeso());

        //Creamos 1 servidor y 1 portatil con el constructor por defecto
        Servidor s3 = new Servidor();
        Portatil p3 = new Portatil();

        //Les damos valores con los set
        System.out.println("---Servidor 3---");
        s3.setRam(pedirRam());
        s3.setDisco(pedirDisco());
        s3.setProcesador(pedirProcesador());
        s3.setGrafica(pedirGrafica());
        s3.setPrecio(pedirPrecio());
        s3.setTamanoMonitor(pedirMonitor());
        s3.setTeclado(pedirTeclado());
        s3.setRaton(pedirRaton());

        System.out.println("---Portatil 3---");
        p3.setRam(pedirRam());
        p3.setDisco(pedirDisco());
        p3.setProcesador(pedirProcesador());
        p3.setGrafica(pedirGrafica());
        p3.setPrecio(pedirPrecio());
        p3.setMarca(pedirMarca());
        p3.setTamanoPantalla(pedirPantalla());
        p3.setPeso(pedirPeso());

        //Mostramos los datos de los 6
        s1.mostrarDatos();
        s2.mostrarDatos();
        s3.mostrarDatos();
        p1.mostrarDatos();
        p2.mostrarDatos();
        p3.mostrarDatos();
    }
}

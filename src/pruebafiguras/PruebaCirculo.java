
package pruebafiguras;

import figuras.Circulo;
import java.util.Scanner;


public class PruebaCirculo {

   
    public static void main(String[] args) {
       Circulo cir1 = new Circulo();
       Circulo cir2 = new Circulo(10, "Verde");
       Scanner scan = new Scanner(System.in);
       
       cir1.mostrarCiruclo();
       cir2.mostrarCiruclo();
       
       System.out.println("--------------------");
        System.out.println("Setear Circulo 1");
        System.out.println("--------------------");
        System.out.println("Ingrese el radio ");
        cir1.setRadio(scan.nextDouble());
        System.out.println("Ingrese el Color");
        cir1.setColor(scan.next());
        System.out.println("---------------------");
        System.out.println("Datos actualizados");
        cir1.mostrarCiruclo();
    }
    
}

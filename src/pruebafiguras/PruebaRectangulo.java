
package pruebafiguras;

import figuras.Rectangulo;
import java.util.Scanner;


public class PruebaRectangulo {

   
    public static void main(String[] args) {
    Scanner lector = new Scanner(System.in);
        Rectangulo rect1 = new Rectangulo();
        Rectangulo rect2 = new Rectangulo(4, 2, "Azul");
        Rectangulo rect3 = new Rectangulo(4,2);
        
        System.out.println("Largo del Rect1: ");
        rect1.setLargo(lector.nextDouble());
        
        System.out.println("Ancho del Rect1: ");
        rect1.setAncho(lector.nextDouble());
        lector.nextLine();
        System.out.println("Color del Rect1: ");
        rect1.setColor(lector.nextLine());
       
        System.out.println("----------------------------");
        System.out.println("RECTANGULO 1");
        System.out.println("Largo: " + rect1.getLargo());
        System.out.println("Ancho: " + rect1.getAncho());
        System.out.println("Color: " + rect1.getColor());
        System.out.println("----------------");
        System.out.println("Perímetro: " + rect1.calcPerimetro());
        System.out.println("Area: " + rect1.calcArea());
    }
    
}

package pruebafiguras;

import figuras.Rombo;
import java.util.Scanner;

public class PruebaRombo {

    public static void main(String[] args) {
        Rombo rom1 = new Rombo();
        Rombo rom2 = new Rombo(5, 8, 6);
        Scanner scan = new Scanner(System.in);

        rom1.mostrarRombo();
        rom2.mostrarRombo();

        System.out.println("--------------------");
        System.out.println("Setear Rombo 1");
        System.out.println("--------------------");
        System.out.println("Ingrese el lado: ");
        rom1.setLado(scan.nextDouble());
        System.out.println("Ingrese Diagonal Mayor");
        rom1.setdMayor(scan.nextDouble());
        System.out.println("Ingrese Diagonal Menor");
        rom1.setdMenor(scan.nextDouble());
        System.out.println("---------------------");
        System.out.println("Datos actualizados");
        rom1.mostrarRombo();
    }

}

package figuras;
/**
* Clase Rectangulo del proyecto figuras
* @author Pamela Leiva
* @since 2025
*/
//Paso 1: Se crea la clase
public class Rectangulo {

    //Paso 2: Se declaran los atributos de la clase
    private double largo;
    /**
     * Ancho del rectangulo
     */
    private double ancho;
    private String color;

    //Paso 3: Declaracion del o los constructores de la clase
    public Rectangulo() {
        this.largo = 0;
        this.ancho = 0;
        this.color = "Blanco";

    }
/**
 * Constructor full de clase Rectangulo
 * @param largo recibe el largo del rectangulo
 * @param ancho recibe el ancho
 * @param color recibe el color
 */
    public Rectangulo(double largo, double ancho, String color) {
        this.largo = largo;
        this.ancho = ancho;
        this.color = color;
    }

    public Rectangulo(double largo, double ancho) {
        this.largo = largo;
        this.ancho = ancho;
        this.color = "Blanco";
    }

//Paso 4: Declaracion de los metodos set() y get() de los atributos
    public double getLargo() {
        return this.largo;
    }

    public void setLargo(double largo) {
        this.largo = largo;
    }

    public double getAncho() {
        return this.ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public String getColor() {
        return this.color;
    }

    public void setColor(String color) {
        this.color = color;
    }

//Paso 5: Se declaran los metodos de la clase, los cuales definen el comportamiento de los objetos de la clase

    public double calcPerimetro(){
        return(this.largo*2)+(this.ancho*2);
    }
    public double calcArea(){
        return this.largo * this.ancho;
    }
    
}


/*Formula para crear objetos
Nombreclase nombreObjeto = new metodoConstructor
El metodo constructos siempre debe llamarse igual que la clase*/

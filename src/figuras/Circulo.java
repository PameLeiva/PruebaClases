
package figuras;


public class Circulo {
  private double radio;
private String color;

    public Circulo() {
        this.radio = 0;
        this.color = "";
        
    }

    public Circulo(double radio, String color) {
        this.radio = radio;
        this.color = color;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    public double calcCircunferencia(){
        return 2*Math.PI*radio;
    }
public double calcArea(){
    return Math.PI*radio*radio;
}
 public void mostrarCiruclo(){
        System.out.println("--------------------");
        System.out.println("DATOS DEL CIRCULO");
        System.out.println("--------------------");
        System.out.println("Radio "+ radio);
        System.out.println("Color "+ color);
        System.out.println("--------------------");
        System.out.println("Circunferencia: "+ calcCircunferencia());
        System.out.println("Area: "+calcArea());
        System.out.println("--------------------");
    }
}

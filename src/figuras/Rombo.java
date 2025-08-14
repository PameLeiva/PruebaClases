package figuras;

public class Rombo {

    private double lado;
    private double dMayor;
    private double dMenor;

    public Rombo() {
        this.lado = 0;
        this.dMayor = 0;
        this.dMenor = 0;
    }

    public Rombo(double lado, double dMayor, double dMenor) {
        this.lado = lado;
        this.dMayor = dMayor;
        this.dMenor = dMenor;
    }

    public double getLado() {
        return this.lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    public double getdMayor() {
        return this.dMayor;
    }

    public void setdMayor(double dMayor) {
        this.dMayor = dMayor;
    }

    public double getdMenor() {
        return this.dMenor;
    }

    public void setdMenor(double dMenor) {
        this.dMenor = dMenor;
    }

    public double calcArea() {
        return (dMayor*dMenor)/2;
    }

    public double calcPerimetro() {
        return lado * 4;
    }
    public void mostrarRombo(){
        System.out.println("--------------------");
        System.out.println("DATOS DEL ROMBO");
        System.out.println("--------------------");
        System.out.println("Lado: "+ lado);
        System.out.println("Diagonal Mayor: "+ dMayor);
        System.out.println("Diangonal Menos: "+ dMenor);
        System.out.println("--------------------");
        System.out.println("Perimetro: "+ calcPerimetro());
        System.out.println("Area: "+calcArea());
        System.out.println("--------------------");
    }

}


package main;

public class Circulo {
    private double radio;
    
    public Circulo(double radio){
        this.radio=radio;
    }
    
    public double CalcularArea(){
        return 3.1416*radio*radio;
    }
    
    public double CalcularPerimetro(){
        return 2*3.1416*radio;
    }
}


package main;


public class Estudiante {
    private String nombre;
    private double calificacion;
    
    public Estudiante(String nombre, double calificacion){
        this.nombre=nombre;
        this.calificacion=calificacion;
    }
    
    public String Resultado(){
        if(calificacion>=60){
           return "Aprobado";
        }
        else{
           return "Reprobado";
        }
    }
    
    public String getNombre(){
        return this.nombre;
    }
    public double getNota(){
        return this.calificacion;
    }
}

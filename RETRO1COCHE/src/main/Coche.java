
package main;
public class Coche {
    private String marca;
    private String modelo;
   private int anio;
   
   public Coche(String marca, String modelo, int anio){
       this.marca=marca;
       this.modelo=modelo;
       this.anio=anio;
   }
   
   public void MostrarInfo(){
       System.out.println("Marca "+marca);
       System.out.println("Modelo "+modelo);
       System.out.println("Ani o "+anio);
   }
   
}

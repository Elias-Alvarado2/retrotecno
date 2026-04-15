package main;

public class Main {

    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Juan", 60);
        Estudiante estudiante2 = new Estudiante("Pedro", 3);
        System.out.println("El estudiante " + estudiante1.getNombre() + " tiene una nota de: " + estudiante1.getNota() + " y esta " + estudiante1.Resultado());
        System.out.println("El estudiante " + estudiante2.getNombre() + " tiene una nota de: " + estudiante2.getNota() + " y esta " + estudiante2.Resultado());
    }

}

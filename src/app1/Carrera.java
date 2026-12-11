package app1;

public class Carrera {
    public static void main(String[] args) {
        Pista pista= new Pista(20);

        Thread corredorA = new Corredor("A", pista);
        Thread corredorB = new Corredor("B", pista);
        System.out.println("Carrera de hilos ");
        corredorA.start();
        corredorB.start();
    }
    
}

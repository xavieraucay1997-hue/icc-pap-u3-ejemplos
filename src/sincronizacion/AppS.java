package sincronizacion;

public class AppS {
    public static void main(String[] args) throws Exception{

      
       // runEjemplo1();
        //runEjemplo2();
        runEjemplo3();
        

        
    }

    /*
    acceso sin sincronizacion 
     */
    private static void runEjemplo1()throws InterruptedException{
        System.out.println("\nE1 -> sin sincronizacion");
        //Recurso compartido 
        Reserva reserva = new Reserva(1); 
        HiloReserva hiloReserva1 = new HiloReserva("Juan", reserva);  
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);  
        
        hiloReserva1.start();
        hiloReserva2.start();

        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles " + reserva.getDisponibles());
    }
    //aCCESSO con sincronizacion 
    private static void runEjemplo2() throws InterruptedException{
        System.out.println("\nE1 -> sin sincronizacion");
        //Recurso compartido 
        Reserva reserva = new ReservaSincronizada(1); 
        HiloReserva hiloReserva1 = new HiloReserva("Juan", reserva);  
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);  
        
        hiloReserva1.start();
        hiloReserva2.start();

        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Palazas disponibles " + reserva.getDisponibles());
    }

    // aMBOS HIlos pueden ejecutar parte del metodo de manera paralela y paprte del metodo de manera concurrente 

    private static void runEjemplo3() throws InterruptedException{
        System.out.println("\nE1 -> sin sincronizacion");
        //Recurso compartido 
        ReservaMonitor reserva = new ReservaMonitor(1); 
        HiloReserva hiloReserva1 = new HiloReserva("Juan", reserva);  
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);  
        
        hiloReserva1.start();
        hiloReserva2.start();

        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Palazas disponibles " + reserva.getDisponibles());
    }
    
}

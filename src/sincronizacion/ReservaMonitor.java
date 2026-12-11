package sincronizacion;

public class ReservaMonitor extends Reserva {

    //Obj privado utilizado para monitoreo 
    private final Object monitor; 

    public ReservaMonitor(int disponibles) {
        super(disponibles);
        monitor = new Object();
    }

    @Override
    public boolean reservar() {
        String nombre = Thread.currentThread().getName(); 

        //Esta linea de codigo no necesita exclusion mutua 
        System.out.println(nombre + " -> Solicita una reserva ");
        
        // El hilo 1 (Cualquiera que llego primero ) va a intentar adquirir el monitor(obj)
        synchronized(monitor) {
            // inicio de la seccion critica 
            if(disponibles > 0) {
                System.out.println(nombre + " -> encuentra " + disponibles + " plazas ");
            
                //Tiempo de simulacion de espera de la reserva 
                simularProceso();
                disponibles--; 
                System.out.println(nombre + "-> realizo la reserva");
                return true; 
            }

            System.out.println(nombre + " -> no encontro plazas");
            return false; 
        }
    }

    @Override 
    public int getDisponibles() {
        synchronized(monitor) {
            return disponibles; 
        }
    }
}

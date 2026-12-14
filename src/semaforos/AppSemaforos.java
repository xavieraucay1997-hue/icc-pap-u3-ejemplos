package semaforos;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException; 

import semaforos.models.Pedido;
import semaforos.services.PasarelaPago;
import semaforos.services.PasarelaPagoLimitada;

/*
Garantizar el acceso unico para que un hilo pueda usar una seccion critica en un momento determinado 

Limitando al cantidad de hilos que puedan acceder a la seccion critica 
Coordinar varios hilos para que comiencen de manera simultanea 
actualizar comopnentes mediante operaciones atomicas 
combinar varios mecanismos de sincronizacion 
*/
public class AppSemaforos{
    public static void main(String[] args) throws Exception{
       Pedido[] pedidos = new Pedido[]{
        new Pedido(1, "Ana", 120.00),
        new Pedido(2, "Carlos", 85.50),
        new Pedido(3, "Maria", 210.00),
        new Pedido(4, "Pedro", 45.00),
       };
       
        //runEjemplo1(pedidos);
        //runEjemplo2(pedidos);
        runEjemplo3(pedidos);


    }

    //Incorprorar un proceso de cierre por lotes y antes de enviar un lote de pedidos 
    // a pocesamiento bancario todos deben haber completado una pre etapa de validacion. 

    private static void runEjemplo3(Pedido[] pedidos) throws InterruptedException{
        System.out.println("\n\n Ejemplo 3 - Con ciclos de barrera");
        PasarelaPago pasarela = new PasarelaPago(); 
        CyclicBarrier barrier = new CyclicBarrier(pedidos.length);
       Thread[] hilos = new Thread[pedidos.length]; 

         for (int i = 0; i < hilos.length; i++) {
            Pedido p = pedidos[i];
            hilos[i] = new HiloPedido("P-"+p.getId(), ()->{
                try {
                   // Fase 1: Validar cada pedido 
                    p.validar();
                    System.out.println(p + "-> esperado lote");
                    barrier.await(10, TimeUnit.SECONDS);

                    //fASE 2 procesar el pago 
                    pasarela.procesar(p);



                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); 
                }catch (BrokenBarrierException | TimeoutException et){
                    System.out.println(p + " -> Lote cancelado ");
                }
            });
            
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E1 - Finalizado ");

    }

    private static void runEjemplo2(Pedido[] pedidos) throws InterruptedException {
        System.out.println("Ejemplo 2 - con Restricciones");
        PasarelaPagoLimitada pasarela = new PasarelaPagoLimitada(2);
                Thread[] hilos = new Thread[pedidos.length];
        for (int i = 0; i < hilos.length; i++) {
            Pedido p = pedidos[i];
            hilos[i] = new HiloPedido("P-"+p.getId(), ()->{
                try {
                    pasarela.procesar(p);
                } catch (Exception e) {
                    Thread.currentThread().interrupt(); 
                }
            });
            
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E1 - Finalizado ");


    }

    /* Un negocio recibe 4 pedidos simultaneamente 
    todos intentan usar la misma pasarela de pagos 
    Aunque el negocio tiene contratado la pasarela solo para 2 ventas concurrentes  */
    private static void  runEjemplo1(Pedido[] pedidos )throws InterruptedException{
        System.out.println("Ejemplo 1- Sin restricciones");
        // Unica pasarela de pago 
        PasarelaPago pago = new PasarelaPago(); 
        Thread[] hilos = new Thread[pedidos.length];
        for (int i = 0; i < hilos.length; i++) {
            Pedido p = pedidos[i];
            hilos[i] = new HiloPedido("P-"+p.getId(), ()->{
                try {
                    pago.procesar(p);
                } catch (Exception e) {
                    Thread.currentThread().interrupt(); 
                }
            });
            
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E1 - Finalizado ");


    }

    private static void initAll(Thread[] hilos){
        for(Thread thread : hilos){
            thread.start();
        }
    }

    private static void joinAll(Thread[] hilos) throws InterruptedException{
        for(Thread thread : hilos){
            thread.join();
        }
    }
    
    
}

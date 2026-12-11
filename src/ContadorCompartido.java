public class ContadorCompartido {
    private int value; 
    
    public ContadorCompartido() {
        value = 0; 
    }
    /*Sin el sincronized se incrementa a la vez al mismo instante de tiempo e da errores ya que  */
    public synchronized void incrementar(){
        value++;
    }
    public synchronized int getValue() {
        return value;
    }
    
}

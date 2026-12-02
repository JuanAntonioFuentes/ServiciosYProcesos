public class bandejaDePaso {
    private int capacidad;
    private int platosPuestos;

    public bandejaDePaso(){
        this.capacidad=3;
        this.platosPuestos=0;
    }


    public synchronized void Poner() throws InterruptedException{
        
            if (capacidad==platosPuestos) {
                wait();
            }else if (platosPuestos<capacidad){
                platosPuestos++;
                System.out.println("El cocinero a puesto un un plato");
                notifyAll();
                
            }
        
    }

    public synchronized void Quitar(String nombre) throws InterruptedException{
        while (true) {
            if (platosPuestos==0) {
                notifyAll();
                wait();
            }else {
                
                platosPuestos--;
                System.out.println("El camarero: " + nombre +" a quitado un plato");
                notifyAll();
                
            }
        }
    }
}

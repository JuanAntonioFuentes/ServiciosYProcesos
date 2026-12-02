public class Almacen {
    
    private String[] almacen;
    private int contador;

    // Se inicializa en el constructor para que el array exista desde el principio
    public Almacen() {
        this.almacen = new String[10];
        this.contador = 0;
    }

    // synchronized evita que varios hilos modifiquen el array y el contador a la vez
    public synchronized void insertarProducto(String productoID) {
        while (contador>=10) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread();
            }
        }
        almacen[contador]=productoID;
        System.out.println("Se ha añadido el " + productoID + " en la posicion " + contador);
        contador++;
        notifyAll();
    }

    public synchronized void eliminarProducto() {
        while (contador<=0) {
            try {
                wait();
            } catch (InterruptedException e) {
                // TODO: handle exception
            }
            }

                this.contador--;
                System.out.println("Se ha eliminado el " + this.almacen[this.contador]);
                this.almacen[this.contador] = null;
            notifyAll();
    
}}
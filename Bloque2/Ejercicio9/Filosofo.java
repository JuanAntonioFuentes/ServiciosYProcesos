public class Filosofo extends Thread{
    String nombre;
    int tenedor1 ,tenedor2;

    Cena nCena;
    long tiempoAleatorio;
    public Filosofo(Cena nC, String no, int te1, int te2){
        this.nCena = nC;
        this.nombre = no;
        this.tenedor1 = te1;
        this.tenedor2 = te2;
    }

    public void run(){
    try {
        while (true) {
            
        
        tiempoAleatorio = ((int)(Math.random()*4000)+1000);
        
            sleep(tiempoAleatorio);
        
        nCena.coger(nombre, tenedor1,tenedor2);


        tiempoAleatorio = ((int)(Math.random()*4000)+1000);
            sleep(tiempoAleatorio);

        nCena.soltar(nombre, tenedor1,tenedor2);
            
        
        
        }
} catch (InterruptedException ex) {
            System.getLogger(Filosofo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
} catch(Exception e){
            System.out.println("Fallo");
        }
    }
    
}

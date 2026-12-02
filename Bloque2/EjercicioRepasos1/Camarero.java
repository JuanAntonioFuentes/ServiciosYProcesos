public class Camarero extends Thread{
    
    private String nombre;
    private bandejaDePaso bandeja;

    public Camarero(String no, bandejaDePaso bd){
        this.nombre = no;
        this.bandeja = bd;

    }


    public void run(){
        try {
            while (true) {
                long tarda= (long)(Math.random()*5000)+3000;
                sleep(tarda);
            bandeja.Quitar(this.nombre);
            }
        } catch (InterruptedException ex) {
            System.getLogger(Camarero.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

}

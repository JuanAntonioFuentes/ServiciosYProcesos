public class Cocinero extends Thread{
    
    private bandejaDePaso bandeja;

    public Cocinero(bandejaDePaso bd){
        this.bandeja=bd;
    }

    public void run(){

        try {
            while (true) {

            /*long tarda= (long)(Math.random()*5000)+3000;
            sleep(tarda);*/
            bandeja.Poner();
            }
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
}

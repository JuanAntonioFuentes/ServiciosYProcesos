
public class Estanquero extends Thread{
    private String tabaco;
    private String papel;
    private String cerillas;

    private Estanco estanco1;

    
    public Estanquero(Estanco est, String tab,String cer, String pap){
        this.estanco1=est;
        this.tabaco=tab;
        this.papel=pap;
        this.cerillas=cer;
    }

    public void run(){
        try {
            while (true) { 
                estanco1.añadir();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}

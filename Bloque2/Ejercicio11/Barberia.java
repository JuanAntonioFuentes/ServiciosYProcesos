public class Barberia{
    private boolean sillaDisponible;

    private boolean barberoDurmiento;
    
    private int salaEspera;

    private int ClienteEsperando;
    public Barberia(){
        this.sillaDisponible = true;
        this.barberoDurmiento= true;

        this.salaEspera=5;


        this.ClienteEsperando=0;
    }
    public synchronized void CortarPelo() throws InterruptedException {
        
        boolean corteEcho=false;
        if (salaEspera!=5) {
           salaEspera++;
            while ((corteEcho !=true)){
                if (sillaDisponible=true){
                    sillaDisponible=false;
                    salaEspera--;
                    corteEcho=true;
                }else{
                    wait();
                }
            };


            
        }
    }




}
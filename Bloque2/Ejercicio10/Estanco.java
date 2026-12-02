public class Estanco extends Thread{

    private int tabaco;
    private int papel;
    private int cerillas;
    private int aleatorio1;
    private int aleatorio2;
    private boolean disponible;
    public Estanco(){
        this.tabaco=0;
        this.papel=0;
        this.cerillas=0;

        this.aleatorio1=0;
        this.aleatorio2=0;

        this.disponible=false;
    }

    public synchronized void coger(String nombre, String lleva) throws InterruptedException {
        int tab=0;
        int pap=0;
        int cer=0;
        
        switch (lleva) {
            case "Tabaco":
                tab=1;
                pap=0;
                cer=0;
                break;
            case "Papel":
                tab=0;
                pap=1;
                cer=0;
                break;
            case "Cerillas":
                tab=0;
                pap=0;
                cer=1;
                break;
            default:
                break;
        }

        while (!disponible || (this.tabaco != tab) || (this.papel != pap) || (this.cerillas != cer)) {
            wait();
        }
        
        this.disponible=true;
        System.out.println(nombre+(" esta fumando"));
        int tiempoAleatorio = ((int)(Math.random()*3000)+3000);
        sleep(tiempoAleatorio);
        System.out.println(nombre+(" ha acabado de fumar"));

        this.tabaco=0;
        this.papel=0;
        this.cerillas=0;

        this.disponible=false;
        notifyAll();
    }

    public synchronized void añadir() {
        try {
            while (disponible) {
                wait();
            }
            
            do {
                this.aleatorio1=(int)((Math.random()*3)+1);
                this.aleatorio2=(int)((Math.random()*3)+1);
            } while (aleatorio1==aleatorio2);
            
            this.tabaco=0;
            this.papel=0;
            this.cerillas=0;

            if ((this.aleatorio1==1)||(this.aleatorio2==1)) {
                this.tabaco=1;
                System.out.println("El estanquero a sacado tabaco");
            }

            if ((this.aleatorio1==2)||(this.aleatorio2==2)) {
                this.papel=1;
                System.out.println("El estanquero a sacado papel");
            }
            if ((this.aleatorio1==3)||(this.aleatorio2==3)) {
                this.cerillas=1;
                System.out.println("El estanquero a sacado cerillas");
            }
            
            disponible=true;
            notifyAll();
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
public class Cena {
    
    private boolean []disponible;
    public Cena(){
        this.disponible = new boolean[5];
        for (int i = 0; i < disponible.length; i++) {
            this.disponible[i]=true;
        }
    }


    public synchronized void coger(String nombre,int tenedor1, int tenedor2){
        
        while ((disponible[tenedor1]==false)||(disponible[tenedor2]==false)) {
            
            try {
                wait();    
            } catch (Exception e) {
                // TODO: handle exception
            }
        }    
            disponible[tenedor1]=false;
            disponible[tenedor2]=false;
            System.out.println("El " + nombre + " esta comiendo");
        
        };

    public synchronized void soltar(String nombre, int tenedor1, int tenedor2){

            disponible[tenedor1]=true;
            disponible[tenedor2]=true;
            notifyAll();
            System.out.println("El "+ nombre+" ha soltado los tenedores");
        };
}

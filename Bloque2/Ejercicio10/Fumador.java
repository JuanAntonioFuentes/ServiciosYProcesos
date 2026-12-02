public class Fumador extends Thread{

    private Estanco estanco ;
    private String nombre;
    private String articulo;

    public Fumador(Estanco est, String nom, String lleva) {
        this.estanco = est;
        this.nombre = nom;
        this.articulo = lleva;
    }
    

    public void run(){
        try {
            while (true) {
                estanco.coger(this.nombre,this.articulo);
            }
        } catch (Exception e) {
        }
    }
}

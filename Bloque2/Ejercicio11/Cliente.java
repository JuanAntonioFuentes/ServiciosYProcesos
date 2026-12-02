public class Cliente{
    private Barberia barberia1;

    public Cliente(Barberia bar){
        this.barberia1=bar;
    }


    public void run(){
        int cliente;
        while (true) {
            barberia1.CortarPelo();
        }
    }
}
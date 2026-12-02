public class main {
    public static void main(String[] args){
        Barberia barberia1 = new Barberia();

        Barbero barbero1 = new Barbero(barberia1);

        Cliente clientes = new Cliente(barberia1);
        
    }
}

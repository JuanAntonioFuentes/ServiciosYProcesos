public class main {
    public static void main(String[] args) {
        
        bandejaDePaso bd = new bandejaDePaso();
        
        Camarero camarero1 = new Camarero("Juan", bd);
        Camarero camarero2 = new Camarero("Antonio", bd);

        Cocinero cocinero = new Cocinero(bd);


        cocinero.start();
        camarero1.start();
        camarero2.start();



    }
}

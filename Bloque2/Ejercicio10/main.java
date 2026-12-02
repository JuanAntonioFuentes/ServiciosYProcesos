public class main{
    public static void main(String[] args) {
        Estanco estanco1 = new Estanco();
        
        String tab = "Tabaco";
        String cer = "Cerillas";
        String pap = "Papel";


        Fumador fumador1 = new Fumador(estanco1,"fumador 1", tab);
        Fumador fumador2 = new Fumador(estanco1, "fumador 2", cer);
        Fumador fumador3 = new Fumador(estanco1, "fumador 3 ", pap);
        
        Estanquero estanquero1 = new Estanquero(estanco1, tab,cer,pap);

        fumador1.start();
        fumador2.start();
        fumador3.start();

        estanquero1.start();
    }
}
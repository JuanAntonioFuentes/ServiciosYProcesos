public class main {
    public static void main(String[] args) {
        Cena cena1 = new Cena();

        Filosofo filosofo1 = new Filosofo(cena1, "filosofo 0", 0, 1);
        Filosofo filosofo2 = new Filosofo(cena1, "filosofo 1", 1, 2);
        Filosofo filosofo3 = new Filosofo(cena1, "filosofo 2", 2, 3);
        Filosofo filosofo4 = new Filosofo(cena1, "filosofo 3", 3, 4);
        Filosofo filosofo5 = new Filosofo(cena1, "filosofo 4", 4, 0);


        filosofo1.start();
        filosofo2.start();
        filosofo3.start();
        filosofo4.start();
        filosofo5.start();
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Tenedor[] tenedores = new Tenedor[5];
        for (int i = 0; i < 5; i++) {
            tenedores[i] = new Tenedor(i);
        }

        Filosofo[] filosofos = new Filosofo[5];
        for (int i = 0; i < 5; i++) {
            filosofos[i] = new Filosofo(i, null, null)
        }
    }
}

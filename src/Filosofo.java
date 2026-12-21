public class Filosofo extends Thread{

    private int id;
    private Tenedor pri_tenedor;
    private Tenedor seg_tenedor;

    public Filosofo(int id, Tenedor pri_tenedor, Tenedor seg_tenedor) {
        this.id = id;
        this.pri_tenedor = pri_tenedor;
        this.seg_tenedor = seg_tenedor;
    }

    @Override
    public void run(){ //comer y pensar
        for (int i = 0; i < 5; i++) {
            System.out.println("Filósof@ " + id + " Yo eligo el tenedor o el tenedor me elige a mi...?");
            try {
                Thread.sleep((int) (Math.random() * 500));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            public synchronized void comer(Tenedor pri, Tenedor seg){
                System.out.println("comiendo...comiendo");
                try {
                Thread.sleep((int) (Math.random() * 500));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            }

        }
    }
}

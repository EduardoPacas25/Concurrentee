package Contador;

public class TareaIncremento implements Runnable{
    private Contador contador;

    public TareaIncremento(Contador contador) {
        this.contador = contador;
    }

    @Override
    public void run(){

        System.out.println("Hilo ejecutandose" + Thread.currentThread().getName());
        //Invocar los metodos que ejecutará en el hilo
        try {
            Thread.sleep(3000);
            for (int i = 0; i <= 10000; i++) {
                contador.incrementar();
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

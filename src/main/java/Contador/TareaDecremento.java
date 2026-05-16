package Contador;

public class TareaDecremento implements Runnable{
    private Contador contador;

    public TareaDecremento(Contador contador) {
        this.contador = contador;
    }

    @Override
    public void run(){

        try {

            Thread.sleep(8000);
            for (int i = 0; i < 100; i++) {
                //while (contador.getValor() != 0) {
                    contador.decrementar();

            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Invocar a decrementar
    // Decidir el tiempo en el sleep
    // Decidir si es necesario el for
}

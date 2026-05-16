import Contador.Contador;
import Contador.TareaIncremento;
import Contador.TareaDecremento;

public class MainContador {

    public static void main(String[] args){

        Contador contador = new Contador();
        TareaIncremento tarea = new TareaIncremento(contador);
        TareaDecremento tarea2 = new TareaDecremento(contador);

        Thread hilo1 = new Thread(tarea);
        Thread hilo2 = new Thread(tarea);
        Thread hilo3 = new Thread(tarea2);

        System.out.println("Estado actual del hilo" + hilo1.getName()+ " - " + hilo1.getState());

        //Crear nuevo metodo de tarea

        hilo1.start();
        hilo2.start();
        // Crear otro hilo
        hilo3.start();

        System.out.println("Estado actual del hilo" + hilo1.getName()+ " - " + hilo1.getState());

        try{
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (Exception e){
            e.printStackTrace();
        }

        System.out.println("Estado actual del hilo" + hilo1.getName()+ " - " + hilo1.getState());
        System.out.println("Valor de incremento desde el hilo principal " + contador.getValor());
    }
}

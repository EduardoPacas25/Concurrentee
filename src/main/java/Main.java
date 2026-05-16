import Prueba.EjemploRunnable;
import Prueba.EjemploThread;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        //Crear el objeto de Thread
        EjemploThread hilo2 = new EjemploThread();

        //Cambia de estado de new a runnable
        hilo2.start();

        //Todos los demás hilos quedan en estado waiting
        try {
            //hilo2.join();
        } catch (Exception e) {
            e.printStackTrace();
            //Mensaje personalizado para el usuario final
            System.out.println("Error en el hilo 2");
        }

        //
        System.out.println("Hilo principal ejecutandose");

        // Crear el objeto de runnable
        EjemploRunnable tarea = new EjemploRunnable();

        //Crear el hilo para implementar la tarea
        Thread hilo3 = new Thread(tarea);

        hilo3.start();
    }
}

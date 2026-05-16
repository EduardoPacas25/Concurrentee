package Prueba;

import java.nio.channels.ScatteringByteChannel;

public class EjemploThread extends Thread{

    @Override
    public void run(){
        //Al ejecutarse cambia al estado running
        try {
            System.out.println("Esperando hilo 2");
            Thread.sleep(5000);
        } catch (Exception e){
            e.printStackTrace();
        }
        System.out.println("Hilo 2 Ejecutandose");
    }
}

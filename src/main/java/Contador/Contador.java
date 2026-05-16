package Contador;

public class Contador {

    private int valor;
    // Soncronizacion
    private Object lock = new Object();

    public Contador() {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    // La lógica de cómo incrementar
//    public synchronized void incrementar() {
//        this.valor ++;
//    }

    public void incrementar () {
        synchronized (lock){
            this.valor++;
        }
    }

    // Crear un método para decrementar de 10 en 10, si el valor = 1000

    public void decrementar () {
        if (this.valor >= 100) {
            synchronized (lock) {
                this.valor -= 10;
            }
        }
    }
}

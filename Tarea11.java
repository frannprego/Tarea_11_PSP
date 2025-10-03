import java.util.Random;

public class Tarea11 implements Runnable {
     String nombre;
     int posicion;
     Thread hiloSiguiente;
     Random aleatorio = new Random();
       int HilosTotales = 5;

    public Tarea11(String idHilo, int posicion) {
        this.nombre = idHilo;
        this.posicion = posicion;
    }
    public void run() {
        System.out.println(nombre + " (Posición " + posicion + ") ha comenzado ");
        try {
            if (posicion < HilosTotales) {
                hiloSiguiente = new Thread(new Tarea11("Hilo-" + (posicion + 1), posicion + 1));
                hiloSiguiente.start();
            }
            for (int i = 1; i <= 5; i++) {
                System.out.println("Soy " + nombre + " en la iteración " + i);
                Thread.sleep(100 + aleatorio.nextInt(501));
            }
            if (hiloSiguiente != null) {
                hiloSiguiente.join();
            }
            System.out.println("Finaliza " + nombre);
        } catch (InterruptedException e) {
            System.err.println("Error en " + nombre + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Thread inicio = new Thread(new Tarea11("Hilo-1", 1));
        inicio.start();
    }
}



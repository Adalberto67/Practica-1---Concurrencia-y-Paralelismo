import java.util.ArrayList;
import java.util.List;

public class EM_Monitor {

    // Recurso compartido: contador protegido por el lock intrínseco del objeto 
    static class ContadorCompartido {
        private int valor = 0;

        // Sección crítica protegida por el monitor del objeto 
        public synchronized void incrementar() {
            valor++; // Sección crítica
        }

        public synchronized int obtener() {
            return valor;
        }
    }

    // Tarea de trabajo: realiza N incrementos sobre el contador 
    static class Trabajador implements Runnable {
        private final ContadorCompartido contador;
        private final int repeticiones;

        public Trabajador(ContadorCompartido contador, int repeticiones) {
            this.contador = contador;
            this.repeticiones = repeticiones;
        }

        @Override
        public void run() {
            for (int i = 0; i < repeticiones; i++) {
                contador.incrementar();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        final int HILOS = 8;
        final int INCREMENTOS_POR_HILO = 200_000;
        final int ESPERADO = HILOS * INCREMENTOS_POR_HILO;

        ContadorCompartido contador = new ContadorCompartido();
        List<Thread> pool = new ArrayList<>(HILOS);

        long t0 = System.nanoTime();
        for (int i = 0; i < HILOS; i++) {
            Thread th = new Thread(new Trabajador(contador, INCREMENTOS_POR_HILO), "MON-" + i);
            pool.add(th);
            th.start();
        }
        for (Thread th : pool) th.join();
        long t1 = System.nanoTime();

        System.out.println("=== Exclusión Mutua con MONITOR ===");
        System.out.println("Hilos: " + HILOS + " | Incrementos por hilo: " + INCREMENTOS_POR_HILO);
        System.out.println("Valor ESPERADO: " + ESPERADO);
        System.out.println("Valor OBTENIDO: " + contador.obtener());
        System.out.printf("Tiempo total: %.3f ms%n", (t1 - t0) / 1_000_000.0);
    }
}



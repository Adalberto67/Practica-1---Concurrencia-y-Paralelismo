import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class EM_Semaforo {

    // Recurso compartido: contador protegido por semáforo 
    static class ContadorCompartido {
        private int valor = 0;                       // No es atómico por sí solo
        private final Semaphore mutex = new Semaphore(1, true); // Semáforo binario justo

        // Sección crítica: incrementa el contador de forma protegida 
        public void incrementar() throws InterruptedException {
            mutex.acquire();        // Pide el candado
            try {
                valor++;            // Sección crítica
            } finally {
                mutex.release();    // Libera el candado
            }
        }

        public int obtener() {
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
                try {
                    contador.incrementar();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        final int HILOS = 8;
        final int INCREMENTOS_POR_HILO = 200_000; // sube/baja según tu máquina
        final int ESPERADO = HILOS * INCREMENTOS_POR_HILO;

        ContadorCompartido contador = new ContadorCompartido();
        List<Thread> pool = new ArrayList<>(HILOS);

        long t0 = System.nanoTime();
        for (int i = 0; i < HILOS; i++) {
            Thread th = new Thread(new Trabajador(contador, INCREMENTOS_POR_HILO), "SEM-" + i);
            pool.add(th);
            th.start();
        }
        for (Thread th : pool) th.join();
        long t1 = System.nanoTime();

        System.out.println("=== Exclusión Mutua con SEMÁFORO ===");
        System.out.println("Hilos: " + HILOS + " | Incrementos por hilo: " + INCREMENTOS_POR_HILO);
        System.out.println("Valor ESPERADO: " + ESPERADO);
        System.out.println("Valor OBTENIDO: " + contador.obtener());
        System.out.printf("Tiempo total: %.3f ms%n", (t1 - t0) / 1_000_000.0);
    }
}


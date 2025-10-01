import java.util.concurrent.Semaphore;

// Simula un recurso compartido con un número limitado de accesos simultáneos.
class PuestoAtencion {
    
    private final Semaphore semaforo = new Semaphore(2);

    public void usarPuesto(String nombreUsuario) {
        try {
            System.out.println(nombreUsuario + " está intentando acceder a un puesto.");
            
            semaforo.acquire();

            System.out.println(">> " + nombreUsuario + " HA CONSEGUIDO un puesto y está siendo atendido.");
            // Simula el tiempo que el usuario utiliza el puesto.
            Thread.sleep((long) (Math.random() * 3000) + 1000);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("El hilo fue interrumpido: " + e.getMessage());
        } finally {
            // Libera el permiso, permitiendo que otro hilo bloqueado pueda acceder.
            System.out.println("<< " + nombreUsuario + " ha liberado su puesto.");
            semaforo.release();
        }
    }
}


class Usuario extends Thread {
    private final PuestoAtencion puesto;

    public Usuario(String nombre, PuestoAtencion puesto) {
        super(nombre);
        this.puesto = puesto;
    }

    @Override
    public void run() {
        puesto.usarPuesto(this.getName());
    }
}

public class SemaforoEjemplo {
    public static void main(String[] args) {
        System.out.println("--- Simulación de Puestos de Atención con Semáforos (Capacidad: 2) ---");
        
        PuestoAtencion puesto = new PuestoAtencion();

        // Se crean 5 usuarios (hilos) que competirán por los 2 puestos.
        for (int i = 1; i <= 5; i++) {
            Usuario usuario = new Usuario("Usuario-" + i, puesto);
            usuario.start();
        }
    }
}

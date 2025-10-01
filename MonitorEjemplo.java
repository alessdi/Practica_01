
class CuentaBancaria {
    private double saldo = 0;


    public synchronized void depositar(double monto, String nombreHilo) {
        System.out.println(nombreHilo + " intenta depositar " + monto);
        double saldoAnterior = saldo;
        saldo += monto;
        System.out.println("-> Depósito exitoso por " + nombreHilo + ". Saldo anterior: " + saldoAnterior + ", Saldo actual: " + saldo);
    }


    public synchronized void retirar(double monto, String nombreHilo) {
        System.out.println(nombreHilo + " intenta retirar " + monto);
        if (saldo >= monto) {
            double saldoAnterior = saldo;
            saldo -= monto;
            System.out.println("<- Retiro exitoso por " + nombreHilo + ". Saldo anterior: " + saldoAnterior + ", Saldo actual: " + saldo);
        } else {
            System.out.println("!! " + nombreHilo + " no pudo retirar. Saldo insuficiente.");
        }
    }

    public synchronized double getSaldo() {
        return saldo;
    }
}


class Cliente implements Runnable {
    private final CuentaBancaria cuenta;
    private final String nombre;

    public Cliente(CuentaBancaria cuenta, String nombre) {
        this.cuenta = cuenta;
        this.nombre = nombre;
    }

    @Override
    public void run() {
       
        cuenta.depositar(100, nombre);
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        cuenta.retirar(50, nombre);
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        cuenta.depositar(200, nombre);
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        cuenta.retirar(100, nombre);
         try { Thread.sleep(100); } catch (InterruptedException e) {}
        cuenta.depositar(50, nombre);
    }
}


public class MonitorEjemplo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Simulación de Cuenta Bancaria con Monitores (synchronized) ---");
        
        CuentaBancaria cuentaCompartida = new CuentaBancaria();


        Thread cliente1 = new Thread(new Cliente(cuentaCompartida, "Cliente-1"));
        Thread cliente2 = new Thread(new Cliente(cuentaCompartida, "Cliente-2"));

        cliente1.start();
        cliente2.start();
        
       
        cliente1.join();
        cliente2.join();

        System.out.println("\n==============================================");
        System.out.println("Todas las operaciones han finalizado.");
        // Cada cliente deposita (100+200+50) y retira (50+100), un neto de 200.
        // Como son dos clientes, el saldo final esperado es 400.
        System.out.println("Saldo final de la cuenta: " + cuentaCompartida.getSaldo());
        System.out.println("==============================================");
    }
}
public class CuentaBancaria implements Runnable {
    // Usamos una única cuenta compartida
    private final Cuenta cta = new Cuenta();

    public static void main(String[] args) {
        CuentaBancaria cb = new CuentaBancaria();
        // Creamos solo 2 hilos (dos personas usando la misma tarjeta de débito)
        Thread c1 = new Thread(cb, "Francisco");
        Thread c2 = new Thread(cb, "Emiliana");
        
        c1.start();
        c2.start();
    }

    @Override
    public void run() {
        // Hacemos que cada persona intente realizar 4 retiros de 15 de forma continua
        for (int x = 0; x < 4; x++) {
            hacerRetiro(15);
            if (cta.getBalance() < 0) {
                System.out.println("!!! ALERTA: ¡La cuenta se ha sobregirado! !!!");
            }
            // Al salir del método sincronizado, obligamos al hilo actual a 
            // soltar la CPU por 10 milisegundos.
            try {
                Thread.sleep(10); 
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // OPCIÓN A: Versión INSEGURA (Sin synchronized)
    // Quita el comentario de abajo para ver el desastre (Sobregiro)
    // OPCIÓN B: Versión SEGURA (Con bloque synchronized)
    // Comenta la firma de arriba y descomenta esta para ver cómo se arregla:
    // private synchronized void hacerRetiro(int monto) {    
    private void hacerRetiro(int monto) {
        if (cta.getBalance() >= monto) {
            System.out.println(Thread.currentThread().getName() + " está a punto de retirar.");
            
            try {
                // Simulamos el retraso de la red del banco de 500ms.
                // Aquí es donde el otro hilo se mete si no está sincronizado.
                Thread.sleep(500);
            } catch (InterruptedException ex) { 
                Thread.currentThread().interrupt(); 
            }
            
            cta.retirar(monto);
            System.out.println(Thread.currentThread().getName() + " retiró $" + monto + ". Balance actual: $" + cta.getBalance());
        } else {
            System.out.println("No hay suficiente saldo para " + Thread.currentThread().getName() + ". Balance: $" + cta.getBalance());
        }
    }
}

class Cuenta {
    private int balance = 50; // Saldo inicial

    public int getBalance() {
        return balance;
    }

    public void retirar(int monto) {
        balance = balance - monto;
    }
}
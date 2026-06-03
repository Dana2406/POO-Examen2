public class ThreadRunnable extends Thread implements Runnable {
	public void run() {
		System.out.println("Corriendo...");
	}
	public static void main(String[] args) {
		// Cual es la que si corre sin problema?
		//new Runnable(ThreadRunnable).start();		// Es una interface y no recibe un objeto
		//new Thread(ThreadRunnable).run();			// No recibe la instancia del objeto
		new Thread(new ThreadRunnable()).start();	// Funciona porque recibe la clase que implementa Runnable
		new ThreadRunnable().start();				// Funciona porque extiende de Thread.
	}
}
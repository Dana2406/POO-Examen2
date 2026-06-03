public class ThreadException implements Runnable {
	public void run() {
		System.out.println("Run");
		throw new RuntimeException("Un problema");
	}

	public static void main(String[] args) {
		// Cual es el orden de salida?
		System.out.println("Inicio del metodo");
		Thread t = new Thread(new ThreadException());
		t.start();
		System.out.println("Fin del metodo");
	}
}
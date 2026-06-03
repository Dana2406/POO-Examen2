public class ThreadNombre {
	public static void main(String [] args) {
		MiClase mc = new MiClase();
		Thread uno = new Thread(mc);
		Thread dos = new Thread(mc);
		Thread tres = new Thread(mc);
		uno.setName("Fernando");
		dos.setName("Lucia");
		tres.setName("Ricardo");
		uno.setPriority(10); // Thread.MAX_PRIORITY (10)
		dos.setPriority(5);	// Thread.NORM_PRIORITY (5)
		tres.setPriority(1); // Thread.MIN_PRIORITY (1) 
		uno.start();
		dos.start();
		tres.start();
	}
}

class MiClase implements Runnable {
	public void run() {
		for (int x = 1; x <= 5; x++) {
			System.out.println("Corre: " + Thread.currentThread().getName() + ", x es: " + x);
			try {
				Thread.sleep(500);
			} catch (InterruptedException ex) { }
		}
	}
}


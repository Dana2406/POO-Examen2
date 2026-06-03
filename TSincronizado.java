class Proceso implements Runnable {
	private String nombre;
	protected static int P = 0;

	public Proceso(String n) {
		nombre = n;
	}
	public synchronized void run() {
		//synchronized(this) {
			try {
				System.out.println(nombre);
			} catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
}

public class TSincronizado {
	public static void main(String args[]) {
		Proceso proceso1 = new Proceso("Proceso 1");
		Proceso proceso2 = new Proceso("Proceso 2");
		Proceso proceso3 = new Proceso("Proceso 3");
		while(Proceso.P < 6) {
			Thread p1 = new Thread(proceso1);
			Thread p2 = new Thread(proceso2);
			Thread p3 = new Thread(proceso3);
			p1.start();
			p2.start();
			p3.start();
			Proceso.P++;
			try { Thread.sleep(500); } 
			catch (Exception e) { e.printStackTrace(); }
		}
	}
}
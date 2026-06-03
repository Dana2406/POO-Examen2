class MiThread extends Thread {
	MiThread() {
		System.out.print("MiThread");
	}
	public void run() { System.out.println(" A"); }
}

public class ThreadAnonimo {
	public static void main(String[] args) {
		Thread t = new MiThread() {
			public void run() { System.out.println(" B"); }
		};
		t.start();
	}
}
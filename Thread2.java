public class Thread2 {
	public static void main(String args[]) {
		Hola h = new Hola();
		Thread t = new Thread(h);
		t.start();
	}
}

class Hola implements Runnable {
	int i;
	public void run() {
		i = 0;
		while(true) {
			System.out.println("Hola "+ i++);
			if(i==10) {
				break;
			}
		}
	}
}
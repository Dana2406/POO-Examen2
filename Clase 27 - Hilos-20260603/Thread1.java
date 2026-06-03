public class Thread1 {
	public static void main(String[] args) {
		HolaMundo h = new HolaMundo();
		h.start();
	}
}

class HolaMundo extends Thread {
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
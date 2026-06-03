public class NPException {
	static void prueba() {
		try {
			String x = null;
			System.out.println(x.toString() + "");
		} finally {
			System.out.println("Finally en pruebas");
		}
	}
	public static void main(String[] args) {
		try {
			prueba();
		} catch(NullPointerException npe) {
			System.out.println("NullPointerException: "+npe.getMessage());
		} catch(Exception e) {
			System.out.println("Exception: "+e.getMessage());
		} finally {
			System.out.println("Finally del main");
		}
	}
}
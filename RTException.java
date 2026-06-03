public class RTException {
	public static void metodo() {
		System.out.println("Antes del RuntimeException en metodo()");
		throw new RuntimeException();
		// System.out.println("Después del RuntimeException en metodo()");
	}
	public static void main(String[] args) {
		try {
			System.out.println("Antes de la llamada metodo() en main");
			metodo();
			System.out.println("Después de la llamada metodo() en main");
		} catch(Exception e) {
			System.out.println("Catch: "+e.getMessage());
		} finally {
			System.out.println("Finally");
		}
	}
}
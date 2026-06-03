public class DivisionException {
	public static void main(String[] args) {
		// Mate mate = new Mate();
		var mate = new Mate(); // Inferencia de tipos (Java 10+)
		try {
			double resultado = mate.division(10, 0);
			System.out.println(resultado);
		} catch(MateException | ArithmeticException ma) { // Multi-catch (Java 7+)
			System.out.println("MateException: "+ma.getMessage());
		} finally {
			System.out.println("Adios.");
		}
	}
}
class Mate {
	public double division(int num1, int num2) throws MateException {
		if(num2 == 0) {
			throw new MateException("La division entre 0 no existe");
		} else {
			return (double) num1 / num2;
		}
	}
}
class MateException extends Exception {
	public MateException(String mensaje) {
		super(mensaje);
	}
}
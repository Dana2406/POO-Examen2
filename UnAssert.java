public class UnAssert {
	public static int y;

	public static int bo(int x) {
		System.out.println("bo");
		return y = x;
	}
	public static int ta(int z) {
		System.out.println("ta");
		return y = z;
	}
	public static void main(String[] args) {
		int t = 4;
		// El assert solo entra cuando es FALSO y solo al primero y termina.
		assert t > 1:bo(8);  // TRUE
		// assert t < 4:ta(7);  // FALSE
		assert t < 3:bo(6);	 // FALSE
		System.out.println("Hola");
	}
} 
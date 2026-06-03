public class Varargs {
	public static void main(String[] args) {
		String[] nombres = { "Julio", "Mario", "Carlos" };
		listado(nombres);
		float media = promedio(23, 35, 21, 20, 22, 25, 24);
		System.out.println("La media de edades es: "+media);
	}
	/*public static void listado(String[] nombres) {
		for(String nombre: nombres) {
			System.out.println("String[]:"+nombre);
		}
	}*/
	public static void listado(String... nombres) {
		for(String nombre: nombres) {
			System.out.println("String...:"+nombre);
		}
	}
	public static float promedio(int... edades) {
		int suma = 0;
		for(int num: edades) {
			suma += num;
		}
		return (float)(suma)/edades.length;
	}
}
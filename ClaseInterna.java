class Linea {
	public class Punto { public int x, y; }
	public Punto getPunto() { return new Punto(); }
}

class Triangulo {
	public Triangulo() {
		// Crear referencias hacia la clase interna.
		Linea.Punto np = new Linea().new Punto(); // Las referencia y las instancias
		Linea.Punto mp = new Linea().getPunto(); // Regresa la instancia.
		Linea l = new Linea();
		Linea.Punto lp = l.new Punto();	// Por el objeto referenciado.

		np.x = 1;	np.y = 2;
		mp.x = 3;	mp.y = 4;
		lp.x = 5;	lp.y = 6;
		System.out.println("np.x = "+np.x+", np.y = "+np.y);
		System.out.println("mp.x = "+mp.x+", mp.y = "+mp.y);
		System.out.println("lp.x = "+lp.x+", lp.y = "+lp.y);
	}
}

public class ClaseInterna {
	public static void main(String[] args) {
		new Triangulo();
	}
}




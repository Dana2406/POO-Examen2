import java.io.*;
import java.util.*;

class Persona implements Serializable {
	/*transient*/ int edad;
	/*transient*/ String nombre;

	Persona(int edad, String nombre) {
		this.edad = edad;
		this.nombre = nombre;
	}
	public int getEdad() { return edad; }
	public String getNombre() { return nombre; }
}

public class Serializar {
	public static void main(String[] args) {
		try {
			Persona p1 = new Persona(20, "Ana");
			Persona p2 = new Persona(21, "Beto");
			Date d = new Date();
			// Serializar
			FileOutputStream fos = new FileOutputStream("./objetos.ser");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(p1);
			oos.writeObject(p2);
			oos.writeObject(d);

			Thread.sleep(5000);

			// Deserializar
			FileInputStream fis = new FileInputStream("./objetos.ser");
			ObjectInputStream ois = new ObjectInputStream(fis);
			Persona op1 = (Persona)ois.readObject();
			Persona op2 = (Persona)ois.readObject();
			Date od = (Date)ois.readObject();

			System.out.println(op1.edad+" "+op1.nombre+"\r\n"+
								op2.edad+" "+op2.nombre+"\r\n"+
								"La fecha serializada es: "+od+"\r\n"+
								"La fecha actual: "+new Date());

			if(fos != null) fos.close();
			if(fis != null) fis.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
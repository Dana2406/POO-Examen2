import java.io.*;

public class EntradaTeclado {
	public static void main(String[] args) {
		File archivo = new File(args[0]);
		try {
			InputStreamReader isr = new InputStreamReader(System.in);
			BufferedReader br = new BufferedReader(isr);
			PrintWriter pw = new PrintWriter(new FileWriter(archivo));
			String linea;
			System.out.println("Introduce el texto del archivo");
			System.out.println("Para salir escribe Bye");
			while( !(("Bye").equals(linea = br.readLine())) ) {
				System.out.println("Se escribe: "+linea);
				pw.println(linea);
			}
			br.close();
			pw.close();
		} catch(IOException ioe) {
			ioe.printStackTrace();
		}
	}
}
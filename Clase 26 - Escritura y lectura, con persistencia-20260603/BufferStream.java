import java.io.*;

public class BufferStream {
	public static void main(String[] args) {
		try {
			BufferedReader entrada = null;
			PrintWriter salida = null;
			try {
				entrada = new BufferedReader(new FileReader(args[0]));
				salida = new PrintWriter(new FileWriter(args[1]));
				String linea;
				while( (linea = entrada.readLine()) != null) {
					salida.println(linea);
				}
			} finally {
				if(entrada != null) entrada.close();
				if(salida != null) salida.close();
			}
		} catch(IOException ioe) {
			ioe.printStackTrace();
		}
	}
}
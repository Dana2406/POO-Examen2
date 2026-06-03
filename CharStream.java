import java.io.*;

public class CharStream {
	public static void main(String[] args) {
		try {
			FileReader entrada = null;
			FileWriter salida = null;
			try {
				entrada = new FileReader(args[0]);
				salida = new FileWriter(args[1]);
				int chars;
				while( (chars = entrada.read()) != -1) {
					salida.write(chars);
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
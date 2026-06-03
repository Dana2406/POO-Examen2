import java.util.Properties;
import java.util.Enumeration;

public class ListaPropiedades {
	public static void main(String[] args) {
		Properties props = System.getProperties();
		props.list(System.out);
	}
}

// java -DmiNombre=Hugo ListaPropiedades
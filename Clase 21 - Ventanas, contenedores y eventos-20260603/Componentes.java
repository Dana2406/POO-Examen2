import java.awt.*;
import javax.swing.*;

public class Componentes {
	
	public static void agregarComponentesAlPanel(Container panel) {
		JButton boton = new JButton("Boton");
		panel.add(boton);
		JLabel etiqueta = new JLabel("Etiqueta");
		panel.add(etiqueta);
		JTextField campoTexto = new JTextField(10);
		panel.add(campoTexto);
	}

	private static void crearGUI() {
		JFrame frame = new JFrame("Ejemplo de Componentes");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		agregarComponentesAlPanel(frame.getContentPane());

		frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.PAGE_AXIS));
		frame.pack();
		frame.setVisible(true);
	}

	public static void main(String[] args) {
		// Mete en un thread para atender el evento.
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				crearGUI();
			}
		});
	}
}

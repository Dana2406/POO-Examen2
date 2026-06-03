import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class PruebaEvento implements ActionListener {
	private JFrame f;
	private JButton b1, b2;

	public PruebaEvento() {
		f = new JFrame("Prueba");
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		b1 = new JButton("Presiona 1");
		b1.setActionCommand("BotonPresionado 1");
		b2 = new JButton("Presiona 2");
		b2.setActionCommand("BotonPresionado 2");
	}

	public void presentarFrame() {
		b1.addActionListener(this);
		f.add(b1, BorderLayout.CENTER);
		b2.addActionListener(this);
		f.add(b2, BorderLayout.WEST);
		f.pack();
		f.setVisible(true);
	}

	public void actionPerformed(ActionEvent evento) {
		System.out.println("Ocurrio una accion");
		System.out.println("El comando del boton es: "+evento.getActionCommand());
	}

	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				PruebaEvento pe = new PruebaEvento();
				pe.presentarFrame();
			}
		});			
	}

}
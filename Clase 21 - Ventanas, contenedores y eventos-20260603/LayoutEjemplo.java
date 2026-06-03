import java.awt.*;
import javax.swing.*;

public class LayoutEjemplo {
	private JFrame f;
	private JButton b1, b2, b3, b4, b5;

	public LayoutEjemplo() {
		f = new JFrame("Ejemplo de Layout Manager");
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		b1 = new JButton("Boton 1");
		b2 = new JButton("Boton 2");
		b3 = new JButton("Boton 3");
		b4 = new JButton("Boton 4");
		b5 = new JButton("Boton 5");
	}

	public void presentarFrame() {
		// Por default la distribucion es BorderLayout
		//f.setLayout(new FlowLayout());
		//f.setLayout(new BoxLayout(f.getContentPane(), BoxLayout.PAGE_AXIS));
		f.setLayout(new GridLayout(3,2));
		f.add(b1);
		f.add(b2);
		f.add(b3);
		f.add(b4);
		f.add(b5);

		f.setSize(500, 400);
		f.pack();
		f.setVisible(true);
	}

	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				LayoutEjemplo le = new LayoutEjemplo();
				le.presentarFrame();
			}
		});	
	}
}
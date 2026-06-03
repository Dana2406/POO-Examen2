import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Dibujo extends JPanel implements MouseListener, MouseMotionListener {
	private JTextField tf;
	int xPresionado, yPresionado;
	int xLiberado, yLiberado;
	int xArrastrando, yArrastrando;

	public Dibujo() {
		JLabel label = new JLabel("Entra y arrastra el mouse");
		add(label);
		tf = new JTextField(30);
		add(tf);
		setPreferredSize(new Dimension(800, 600));
		setBounds(0, 0, 800, 600);
		setBackground(Color.WHITE);
		addMouseListener(this);
		addMouseMotionListener(this);
	}

	public void mouseDragged(MouseEvent ev) {
		Graphics g = getGraphics();
		xArrastrando = ev.getX();
		yArrastrando = ev.getY();
		g.drawLine(xPresionado, yPresionado, xArrastrando, yArrastrando);
		String msg = "Posicion del Mouse Arrastrando x: "+xArrastrando+", y: "+yArrastrando;
		tf.setText(msg);
	}

	public void mousePressed(MouseEvent ev) {
		xPresionado = ev.getX();
		yPresionado = ev.getY();
		String msg = "Posicion del Mouse Presionado en x: "+xPresionado+", y: "+yPresionado;
		System.out.println(msg);
	}

	public void mouseReleased(MouseEvent ev) {
		xLiberado = ev.getX();
		yLiberado = ev.getY();
		String msg = "Posicion del Mouse Liberado en x: "+xLiberado+", y: "+yLiberado;
		System.out.println(msg);
	}

	public void mouseMoved(MouseEvent ev) { }
	public void mouseClicked(MouseEvent ev) { }
	public void mouseEntered(MouseEvent ev) { }
	public void mouseExited(MouseEvent ev) { }

	private static void crearGUI() {
		JFrame frame = new JFrame("Dibujo");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JComponent contenidoPanel = new Dibujo();
		contenidoPanel.setOpaque(true);
		frame.setContentPane(contenidoPanel);
		frame.pack();
		frame.setVisible(true);
	}

	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				crearGUI();
			}
		});
	}
}
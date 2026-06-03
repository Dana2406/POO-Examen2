import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class ListaCombo extends JPanel implements ActionListener, ListSelectionListener {
	JLabel etiqueta;
	private JList<String> lista;
	private String[] strImagenes = { "Iron_man", "Spiderman", "Thor",
									"Capitan_America", "Hulk" };
	public ListaCombo() {
		super(new FlowLayout());
		lista = new JList<String>(strImagenes);
		lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		lista.setSelectedIndex(0);
		lista.addListSelectionListener(this);

		// Crea el combo y lo deja en el indice especificado.
		JComboBox<String> combo = new JComboBox<String>(strImagenes);
		combo.setSelectedIndex(2);
		combo.addActionListener(this);
		// Crea la fuente
		etiqueta = new JLabel();
		etiqueta.setFont(etiqueta.getFont().deriveFont(Font.ITALIC));
		etiqueta.setHorizontalAlignment(JLabel.CENTER);

		actualizarImagenenEtiqueta(strImagenes[lista.getSelectedIndex()]);
		actualizarImagenenEtiqueta(strImagenes[combo.getSelectedIndex()]);
		etiqueta.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));

		add(combo, FlowLayout.LEFT);
		add(etiqueta, FlowLayout.CENTER);
		add(lista, FlowLayout.RIGHT);
	}

	// Escucha al combo
	public void actionPerformed(ActionEvent e) {
		JComboBox cb = (JComboBox)e.getSource();
		String nombre = (String)cb.getSelectedItem();
		actualizarImagenenEtiqueta(nombre);
	}
	// Escucha la lista
	public void valueChanged(ListSelectionEvent e) {
		JList listado = (JList)e.getSource();
		actualizarImagenenEtiqueta(strImagenes[listado.getSelectedIndex()]);
	}

	protected void actualizarImagenenEtiqueta(String nombre) {
		ImageIcon icono = createImageIcon("./img/"+nombre+".png");
		etiqueta.setIcon(icono);
		etiqueta.setToolTipText("Advenger: "+nombre.toLowerCase());
		if(icono != null) {
			etiqueta.setText(null);
		} else {
			etiqueta.setText("Imagen sin encontrar");
		}
	}
	protected static ImageIcon createImageIcon(String ruta) {
		java.net.URL imgURL = ListaCombo.class.getResource(ruta);
		if(imgURL != null) {
			return new ImageIcon(imgURL);
		} else {
			System.err.println("No encontro el archivo " +ruta);
			return null;
		}
	}
	private static void crearGUI() {
		JFrame frame = new JFrame("Uso de Combo y Lista");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JComponent contenidoPanel = new ListaCombo();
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
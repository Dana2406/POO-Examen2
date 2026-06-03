import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CardTab implements ItemListener {
	JPanel cards;
	final static String BOTONPANEL = "Carta con JButton";
	final static String TEXTPANEL = "Carta con JTextField";

	public void addComponentToPanel(Container panel) {
		JPanel comboBoxPane = new JPanel();
		String comboBoxTitulos[] = { BOTONPANEL, TEXTPANEL };
		JComboBox<String> cb = new JComboBox<String>(comboBoxTitulos);
		cb.setEditable(true);
		cb.addItemListener(this);

		comboBoxPane.add(cb);
		// Crea las "cartas"
		JPanel card1 = new JPanel();
		card1.add(new JButton("Boton 1"));
		card1.add(new JButton("Boton 2"));
		card1.add(new JButton("Boton 3"));

		JPanel card2 = new JPanel();
		card2.add(new JTextField("Campo de texto", 20));

		// Crea el panel que contiene las "cards"
		cards = new JPanel(new CardLayout());
		cards.add(card1, BOTONPANEL);
		cards.add(card2, TEXTPANEL);

		panel.add(comboBoxPane, BorderLayout.PAGE_START);
		panel.add(cards, BorderLayout.CENTER);
	}

	public void itemStateChanged(ItemEvent evt) {
		CardLayout cl = (CardLayout)(cards.getLayout());
		cl.show(cards, (String)evt.getItem());
	}

	private static void crearGUI() {
		JFrame frame = new JFrame("Card Layout");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		CardTab cardtab = new CardTab();
		cardtab.addComponentToPanel(frame.getContentPane());
		frame.pack();
		frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		UIManager.put("swing.boldMetal", Boolean.FALSE);
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				crearGUI();
			}
		});
	}
}
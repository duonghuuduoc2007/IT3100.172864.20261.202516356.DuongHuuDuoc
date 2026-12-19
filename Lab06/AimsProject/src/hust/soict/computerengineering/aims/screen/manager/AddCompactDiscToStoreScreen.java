package hust.soict.computerengineering.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
	private JTextField tfArtist;

	public AddCompactDiscToStoreScreen(Store store) {
		super(store);
		setTitle("Add CD");
	}

	@Override
	protected JPanel createCenter() {
		JPanel center = new JPanel(new BorderLayout(10, 10));
		JPanel fields = createBaseFields();
		fields.setLayout(new GridLayout(4, 2, 15, 15));

		fields.add(new JLabel("Artist:"));
		tfArtist = new JTextField(20);
		fields.add(tfArtist);

		JButton btnAdd = new JButton("Add CD");
		btnAdd.addActionListener(new AddCDListener());
		center.add(fields, BorderLayout.CENTER);
		center.add(btnAdd, BorderLayout.SOUTH);
		return center;
	}

	private class AddCDListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent evt) {
			CompactDisc cd = new CompactDisc(tfArtist.getText());
			cd.setTitle(tfTitle.getText());
			cd.setCategory(tfCategory.getText());
			cd.setCost(Float.parseFloat(tfCost.getText()));
			store.addMedia(cd);
			JOptionPane.showMessageDialog(AddCompactDiscToStoreScreen.this, "CD added to store!");
		}
	}

}

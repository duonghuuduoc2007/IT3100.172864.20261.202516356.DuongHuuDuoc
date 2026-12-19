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

import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen{
	private JTextField tfDirector, tfLength;
	
	public AddDigitalVideoDiscToStoreScreen(Store store) {
		super(store);
		setTitle("Add DVD");
	}
	
	@Override
	protected JPanel createCenter() {
		JPanel center=new JPanel(new BorderLayout(10, 10));
		JPanel fields=createBaseFields();
		fields.setLayout(new GridLayout(5, 2, 15, 15));
		
		fields.add(new JLabel("Director:"));
		tfDirector=new JTextField(20);
		fields.add(tfDirector);
		
		fields.add(new JLabel("Length:"));
		tfLength=new JTextField(20);
		fields.add(tfLength);
		
		JButton btnAdd=new JButton("Add DVD");
		btnAdd.addActionListener(new AddDVDListener());
		center.add(fields, BorderLayout.CENTER);
		center.add(btnAdd, BorderLayout.SOUTH);
		return center;
	}

	private class AddDVDListener implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent evt) {
			DigitalVideoDisc dvd=new DigitalVideoDisc(
			tfTitle.getText(),
			tfCategory.getText(),
			tfDirector.getText(),
			Integer.parseInt(tfLength.getText()),
			Float.parseFloat(tfCost.getText())
			);
			store.addMedia(dvd);
			JOptionPane.showMessageDialog(AddDigitalVideoDiscToStoreScreen.this, "DVD added to store!");
		}
	}

}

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

import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen{
	private JTextField tfAuthors;
	
	public AddBookToStoreScreen(Store store) {
		super(store);
		setTitle("Add book");
	}
	
	@Override
	protected JPanel createCenter() {
		JPanel center=new JPanel(new BorderLayout(10, 10));
		JPanel fields=createBaseFields();
		fields.setLayout(new GridLayout(4, 2, 15, 15));
		fields.add(new JLabel("Authors:"));
		tfAuthors=new JTextField(20);
		fields.add(tfAuthors);
		
		JButton btnAdd=new JButton("Add book");
		btnAdd.addActionListener(new AddBookListener());
		center.add(fields, BorderLayout.CENTER);
		center.add(btnAdd, BorderLayout.SOUTH);
		return center;
	}

	private class AddBookListener implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent evt) {
			Book book=new Book();
			book.setTitle(tfTitle.getText());
			book.setCategory(tfCategory.getText());
			book.setCost(Float.parseFloat(tfCost.getText()));
			book.addAuthor(tfAuthors.getText());
			store.addMedia(book);
			JOptionPane.showMessageDialog(AddBookToStoreScreen.this, "Book added to store!");
		}
	}
}

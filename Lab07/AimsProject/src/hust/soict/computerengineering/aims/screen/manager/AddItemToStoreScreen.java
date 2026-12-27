package hust.soict.computerengineering.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerengineering.aims.store.Store;

public abstract class AddItemToStoreScreen extends JFrame{
	protected Store store;
	protected JTextField tfTitle, tfCategory, tfCost;
	
	public AddItemToStoreScreen(Store store) {
		this.store=store;
		Container cp=getContentPane();
		cp.setLayout(new BorderLayout());
		cp.add(createNorth(), BorderLayout.NORTH);
		cp.add(createCenter(), BorderLayout.CENTER);
		
		setTitle("Add item");
		setSize(900, 700);
		setLocationRelativeTo(null);
		setVisible(true);
	}
	JPanel createNorth() {
		JPanel north=new JPanel();
		north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
		north.add(createMenuBar());
		north.add(createHeader());
		return north;
	}
	
	JMenuBar createMenuBar() {
		JMenu menu=new JMenu("Options");
		
		JMenuItem viewStoreItem=new JMenuItem("View store");
		viewStoreItem.addActionListener(new MenuItemListener());
		menu.add(viewStoreItem);
		
		JMenu smUpdateStore=new JMenu("Update store");
		JMenuItem addBookItem=new JMenuItem("Add book");
		JMenuItem addCDItem=new JMenuItem("Add CD");
		JMenuItem addDVDItem=new JMenuItem("Add DVD");
		
		MenuItemListener listener=new MenuItemListener();
		addBookItem.addActionListener(listener);
		addCDItem.addActionListener(listener);
		addDVDItem.addActionListener(listener);
		
		smUpdateStore.add(addBookItem);
		smUpdateStore.add(addCDItem);
		smUpdateStore.add(addDVDItem);
		menu.add(smUpdateStore);
		JMenuBar menuBar=new JMenuBar();
		menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
		menuBar.add(menu);
		return menuBar;
	}
	
	JPanel createHeader() {
		JPanel header=new JPanel();
		header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));
		JLabel title=new JLabel("AIMS");
		title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
		title.setForeground(Color.CYAN);
		header.add(Box.createRigidArea(new Dimension(10, 10)));
		header.add(title);
		header.add(Box.createHorizontalGlue());
		header.add(Box.createRigidArea(new Dimension(10, 10)));
		return header;
	}
	
	private class MenuItemListener implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent evt) {
			String command=evt.getActionCommand();
			if (command.equals("View store")) {
				new StoreManagerScreen(store);
				dispose();
			} else if (command.equals("Add book")) {
				new AddBookToStoreScreen(store);
				dispose();
			} else if (command.equals("Add CD")) {
				new AddCompactDiscToStoreScreen(store);
				dispose();
			} else if (command.equals("Add DVD")) {
				new AddDigitalVideoDiscToStoreScreen(store);
				dispose();
			}
		}
	}
	
	protected abstract JPanel createCenter();
	
	JPanel createBaseFields() {
		JPanel panel=new JPanel();
		panel.setLayout(new GridLayout(3, 3, 2, 2));
		panel.add(new JLabel("Title:"));
		tfTitle=new JTextField(20);
		panel.add(tfTitle);
		
		panel.add(new JLabel("Category:"));
		tfCategory=new JTextField(20);
		panel.add(tfCategory);
		
		panel.add(new JLabel("Cost:"));
		tfCost=new JTextField(20);
		panel.add(tfCost);
		return panel;
	}
}

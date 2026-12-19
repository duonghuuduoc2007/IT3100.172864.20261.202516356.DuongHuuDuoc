package hust.soict.computerengineering.aims.screen.manager;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;

public class MediaStore extends JPanel{
	private Media media;
	public MediaStore(Media media) {
		this.media=media;
		this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		
		JLabel title=new JLabel(media.getTitle());
		title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
		title.setAlignmentX(CENTER_ALIGNMENT);
		
		JLabel cost=new JLabel(""+media.getCost()+" $");
		cost.setAlignmentX(CENTER_ALIGNMENT);
		
		JPanel container=new JPanel();
		container.setLayout(new FlowLayout(FlowLayout.CENTER));
		
		if (media instanceof Playable) {
			JButton playButton=new JButton("Play");
			playButton.addActionListener(new PlayButtonListener());
			container.add(playButton);
		}
		
		this.add(Box.createVerticalGlue());
		this.add(title);
		this.add(cost);
		this.add(Box.createVerticalGlue());
		this.add(container);
		
		this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
	}
	
	private class PlayButtonListener implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent evt) {
			JDialog playDialog=new JDialog();
			playDialog.setTitle("Playing: "+media.getTitle());
			playDialog.setSize(350, 120);
			playDialog.setLocationRelativeTo(null);
			JLabel label=new JLabel("Playing: "+media.getTitle()+" - "+media.getCategory(), JLabel.CENTER);
			playDialog.add(label);
			playDialog.setVisible(true);
		}
	}
}
package hust.soict.computerengineering.test.media;

import java.util.ArrayList;
import java.util.List;

import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;

public class PolymorphismTest {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Media> mediae=new ArrayList<Media>();
		
		CompactDisc cd=new CompactDisc("Artist Name");
		cd.setTitle("Greatest Hits");
		cd.setCategory("Music");
		cd.setCost(15.5f);
		
		DigitalVideoDisc dvd=new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
		
		Book book = new Book();
		book.setTitle("Clean Code");
		book.setCategory("Programming");
		book.setCost(29.99f);
		book.addAuthor("Robert C. Martin");
		
		mediae.add(cd);
		mediae.add(dvd);
		mediae.add(book);
		
		for (Media m:mediae) {
			System.out.println(m.toString());
		}
		
	}

}

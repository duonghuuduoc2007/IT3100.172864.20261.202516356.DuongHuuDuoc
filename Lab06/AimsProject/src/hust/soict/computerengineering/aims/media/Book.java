package hust.soict.computerengineering.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media{
	private List<String> authors=new ArrayList<String>();
	
	public Book() {
		// TODO Auto-generated constructor stub
	}

	public void addAuthor(String authorName) {
		if (!authors.contains(authorName)) {
			authors.add(authorName);
		} else {
			System.out.println("Author is already in the list!");
		}
	}
	
	public void removeAuthor(String authorName) {
		if (authors.contains(authorName)) {
			authors.remove(authorName);
		} else {
			System.out.println("Author is not in the list!");
		}
	}
	
	@Override
	public String toString(){
		return "Book - "+this.getTitle()+" - "+this.getCategory()+" - "+authors+": "+this.getCost()+" $";
	}
}

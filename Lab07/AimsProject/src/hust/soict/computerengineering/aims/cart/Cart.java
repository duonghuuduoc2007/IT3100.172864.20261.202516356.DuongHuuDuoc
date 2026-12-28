package hust.soict.computerengineering.aims.cart;

import java.util.Collections;

import hust.soict.computerengineering.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Cart {
	public static final int MAX_NUMBERS_ORDERED=20;
	private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();
	
	public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

    public void clear() {
        itemsOrdered.clear();
    }
	
	public void addMedia(Media media) {
		if (itemsOrdered.size()<MAX_NUMBERS_ORDERED) {
			itemsOrdered.add(media);
			System.out.println("The media has been added");
			if (itemsOrdered.size()>=MAX_NUMBERS_ORDERED-2) {
				System.out.println("The cart is almost full");
			}
		} else {
			System.out.println("The cart is full");
		}
	}
	
	public void removeMedia(Media media) {
		if (itemsOrdered.remove(media)) {
			System.out.println("The media has been removed");
		} else {
			System.out.println("The media is not in the cart");
		}
	}
	
	public float totalCost() {
		float total=0;
		for (Media media:itemsOrdered) {
			total+=media.getCost();
		}
		return total;
	}
	public void printCart() {
		for (int i=0; i<itemsOrdered.size(); i++) {
			System.out.println((i+1)+". "+itemsOrdered.get(i).toString());
		}
		System.out.printf("The cost is: %.2f\n",totalCost());
	}
	
	public void print() {
		System.out.println("***********************CART***********************");
		System.out.println("Ordered Items:");
		for (int i=0;i<itemsOrdered.size();i++) {
			System.out.println((i+1)+". "+itemsOrdered.get(i).toString());
		}
		System.out.println("Total cost: "+totalCost());
		System.out.println("***************************************************");
	}
	
	public void searchById(int id) {
		boolean found=false;
		for (int i=0;i<itemsOrdered.size();i++) {
			if (itemsOrdered.get(i).getId()==id) {
				System.out.println((i+1)+". "+itemsOrdered.get(i).toString());
				found=true;
			}
		}
		if (!found) {
			System.out.println("No DVD found with ID: "+id);
		}
	}
	public void searchByTitle(String title) {
		boolean found=false;
		for (int i=0;i<itemsOrdered.size();i++) {
			if (itemsOrdered.get(i).isMatch(title)) {
				System.out.println((i+1)+". "+itemsOrdered.get(i).toString());
				found=true;
			}
		}
		if (!found) {
			System.out.println("No DVD found with title: "+title);
		}
	}
	
	public void sortByTitleCost() {
		Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
	}
	
	public void sortByCostTitle() {
		Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
	}
	
	public Media searchByTitleReturnMedia(String title) {
		for (Media media:itemsOrdered) {
			if (media.isMatch(title)) return media;
		}
		return null;
	}
	
	public int numberOfDVDs() {
		int count=0;
		for (Media media:itemsOrdered) {
			if (media instanceof hust.soict.computerengineering.aims.media.DigitalVideoDisc) count++;
		}
		return count;
	}
	
	public void emptyCart() {
		itemsOrdered.clear();
	}
}

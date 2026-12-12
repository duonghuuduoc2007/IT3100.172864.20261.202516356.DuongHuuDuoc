package hust.soict.computerengineering.aims.store;

import hust.soict.computerengineering.aims.media.DigitalVideoDisc;


public class Store {
	private DigitalVideoDisc[] itemsInStore=new DigitalVideoDisc[1000];
	
	public void addDVD(DigitalVideoDisc dvd) {
		for (int i=0;i<itemsInStore.length;i++) {
			if (itemsInStore[i]==null) {
				itemsInStore[i]=dvd;
				System.out.println("The DVD has been added!");
				return;
			}
		}
		System.out.println("The store is full!");
	}
	
	public void removeDVD(DigitalVideoDisc dvd) {
		for (int i=0;i<itemsInStore.length;i++) {
			if (itemsInStore[i]==dvd) {
				itemsInStore[i]=null;
				System.out.println("The DVD has been removed!");
				return;
			}
		}
		System.out.println("The DVD is not found!");
	}
	
	
}

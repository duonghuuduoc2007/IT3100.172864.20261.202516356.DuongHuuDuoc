package hust.soict.computerengineering.aims.media;

import hust.soict.computerengineering.aims.exception.PlayerException;

public class DigitalVideoDisc extends Disc implements Playable {
	private static int nbDigitalVideoDiscs = 0;

	// Create Constructor Methods
	public DigitalVideoDisc(String title) {
		super();
		this.setTitle(title);
		nbDigitalVideoDiscs++;
		this.setId(nbDigitalVideoDiscs);
	}

	public DigitalVideoDisc(String category, String title, float cost) {
		super();
		this.setCategory(category);
		this.setTitle(title);
		this.setCost(cost);
		nbDigitalVideoDiscs++;
		this.setId(nbDigitalVideoDiscs);
	}

	public DigitalVideoDisc(String director, String category, String title, float cost) {
		super(0, director);
		this.setCategory(category);
		this.setTitle(title);
		this.setCost(cost);
		nbDigitalVideoDiscs++;
		this.setId(nbDigitalVideoDiscs);
	}

	public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		super(length, director);
		this.setTitle(title);
		this.setCategory(category);
		this.setCost(cost);
		nbDigitalVideoDiscs++;
		this.setId(nbDigitalVideoDiscs);
	}

	@Override
	public String toString() {
		String result = "DVD -" + this.getTitle();
		if (this.getCategory() != null)
			result += " - " + this.getCategory();
		if (this.getDirector() != null)
			result += " - " + this.getDirector();
		if (this.getLength() > 0)
			result += " - " + this.getLength();
		result += ": " + this.getCost() + " $";
		return result;
	}

	@Override
	public void play() throws PlayerException {
		if (this.getLength() > 0) {
			System.out.println("Playing DVD: " + this.getTitle());
			System.out.println("DVD length: " + this.getLength());
		} else
			throw new PlayerException("ERROR: DVD length is non-positive");
	}
}

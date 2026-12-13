package hust.soict.computerengineering.aims.media;

public class DigitalVideoDisc extends Media{
	private String director;
	private int length;
	private static int nbDigitalVideoDiscs=0;
	
	//Create Accessors and Mutators for DigitalVideoDisc
	public String getDirector() {
		return director;
	}
	public int getLength() {
		return length;
	}
	
	//Create Constructor Methods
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
		super();
		this.director=director;
		this.setCategory(category);
		this.setTitle(title);
		this.setCost(cost);
		nbDigitalVideoDiscs++;
		this.setId(nbDigitalVideoDiscs);
	}
	public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		super();
		this.setTitle(title);
		this.setCategory(category);
		this.director = director;
		this.length = length;
		this.setCost(cost);
		nbDigitalVideoDiscs++;
		this.setId(nbDigitalVideoDiscs);
	}
	
	@Override
	public String toString() {
		String result="DVD -"+this.getTitle();
		if (this.getCategory()!=null) result +=" - "+this.getCategory();
		if (director!=null) result+=" - "+director;
		if (length>0) result+=" - "+length;
		result+=": "+this.getCost()+" $";
		return result;
	}
	
	public boolean isMatch(String title) {
		return this.getTitle().toLowerCase().contains(title.toLowerCase());
	}
}

package hust.soict.computerengineering.aims.media;

public class Track implements Playable{
	private String title;
	private int length;
	
	public Track() {
		super();
	}

	public Track(String title, int length) {
		super();
		this.title=title;
		this.length=length;
	}

	public String getTitle() {
		return title;
	}

	public int getLength() {
		return length;
	}
	
	@Override
	public void play() {
		System.out.println("Playing track: "+this.getTitle());
		System.out.println("DVD length: "+this.getLength());
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this==obj) return true;
		if (!(obj instanceof Track)) return false;
		Track other=(Track) obj;
		return (this.title.equals(other.getTitle()))&&(this.length==other.getLength());
	}
}

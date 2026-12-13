package hust.soict.computerengineering.aims.media;

import java.util.ArrayList;

public class CompactDisc extends Disc{
	private String artist;
	private ArrayList<Track> tracks=new ArrayList<Track>();
	
	public CompactDisc() {
		super();
	}

	public CompactDisc(String artist) {
		super();
		this.artist=artist;
	}
	
	public String getArtist() {
		return artist;
	}
	
	public void addTrack(Track track) {
        if (!tracks.contains(track)) {
            tracks.add(track);
            System.out.println("Track has been added!");
        } else {
            System.out.println("Track already exists in the CD!");
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Track has been removed!");
        } else {
            System.out.println("Track does not exist in the CD!");
        }
    }

    @Override
    public int getLength() {
        int totalLength=0;
        for (Track track:tracks) {
            totalLength+=track.getLength();
        }
        return totalLength;
    }
}


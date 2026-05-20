package hust.soict.dsai.aims.media;

import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable{
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc(int id, String title, String category, String director, int length, float cost, String artist) {
        super(id, title, category, cost, length, director);
        this.artist = artist;
    }

    public void play() {
        for (Track track : tracks) {
            track.play();
        }
    }

    public void addTrack(Track track) {
        if (tracks.contains(track)) {
            System.out.println(track.getTitle() + " already exists.");
        } else {
            tracks.add(track);
            System.out.println(track.getTitle() + " has been added.");
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println(track.getTitle() + " has been removed.");
        } else {
            System.out.println(track.getTitle() + " does not exists.");
        }
    }

    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }

    public String getArtist() {
        return artist;
    }

    @Override
    public String toString() {
        return "CD - " + this.getTitle() + " - " + this.getCategory() + " - " + this.getArtist() + " - " + this.getLength() + ": " + this.getCost() + "$";
    }

}

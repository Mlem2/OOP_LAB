package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;
import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable{
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();
    private static int idCounter = 0;

    public CompactDisc(String title, String category, String director, int length, float cost, String artist) {
        idCounter++;
        super(idCounter, title, category, cost, length, director);
        this.artist = artist;
    }

    public CompactDisc(String title, String category, String director, int length, float cost, String artist, ArrayList<Track> tracks) {
        idCounter++;
        super(idCounter, title, category, cost, length, director);
        this.artist = artist;
        this.tracks = tracks;
    }

    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Playing CD: " + this.getTitle());
            for (Track track : tracks) {
                try {
                    track.play();
                } catch (PlayerException e) {
                    throw e;
                }
            }
        } else {
            throw new PlayerException("ERROR: CD length is non-positive!");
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

    @Override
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

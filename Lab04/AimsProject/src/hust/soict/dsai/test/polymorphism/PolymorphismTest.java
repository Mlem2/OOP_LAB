package hust.soict.dsai.test.polymorphism;

import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;

import java.util.ArrayList;
import java.util.List;

public class PolymorphismTest {
    public static void main(String[] args) {
        List<Media> mediae = new ArrayList<Media>();
        DigitalVideoDisc dvd = new DigitalVideoDisc("Random DVD");
        CompactDisc cd = new CompactDisc(1, "Random CD", "Random category"
                , "Random Director", 12, 10f, "Random artist");
        Book book = new Book(1, "Random CD", "Random category", 12f);

        mediae.add(dvd);
        mediae.add(book);
        mediae.add(cd);

        for(Media media : mediae) {
            System.out.println(media.toString());
        }
    }
}

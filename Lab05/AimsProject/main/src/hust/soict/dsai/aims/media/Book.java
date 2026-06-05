package hust.soict.dsai.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media{

    private List<String> authors = new ArrayList<String>();
    private static int idCounter = 0;

    public Book(String title, String category, float cost) {
        idCounter++;
        super(idCounter, title, category, cost);
    }

    public Book(String title, String category, float cost, List<String> authors) {
        idCounter++;
        super(idCounter, title, category, cost);
        if (authors != null) {
            for (String author : authors) {
                this.authors.add(author);
            }
        }
    }

    public void addAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            authors.add(authorName);
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
            System.out.println(authorName + " has been removed");
        } else {
            System.out.println(authorName + " does not exists");
        }
    }

    @Override
    public String toString() {
        return "Book - " + this.getTitle() + " - " + this.getCategory() + ": " + this.getCost() + "$";
    }
}

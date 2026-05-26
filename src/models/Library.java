package models;

import interfaces.Reportable;
import java.util.ArrayList;

public class Library extends Facility implements Reportable {

    private static final long serialVersionUID = 1L;

    private ArrayList<String> books = new ArrayList<>();

    public Library(String id, String name, String loc) {
        super(id, name, loc, 5000.0, 50);
    }

    public void addBook(String title) {
        books.add(title);
    }

    @Override
    public String generateReport() {

        return "Library : " + name
                + "\nBooks   : " + books.size()
                + "\nCost    : $"
                + String.format("%.0f", calculateOperationalCost());
    }

    @Override
    public String toString() {
        return name + " | Books: " + books.size();
    }
}
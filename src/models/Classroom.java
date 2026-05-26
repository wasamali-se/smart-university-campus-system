package models;

public class Classroom extends AcademicUnit {

    private static final long serialVersionUID = 1L;

    private boolean available;

    public Classroom(String id, String name, String loc, int capacity) {
        super(id, name, loc, capacity, 3);
        this.available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean a) {
        available = a;
    }

    @Override
    public String toString() {
        return name + " | Cap: " + numStudents + " | "
                + (available ? "Available" : "Busy");
    }
}
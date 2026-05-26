package models;

public class Hostel extends Facility {

    private static final long serialVersionUID = 1L;

    private int rooms;

    public Hostel(String id, String name,
                  String loc, int rooms) {

        super(id, name, loc, 8000.0, rooms);

        this.rooms = rooms;
    }

    @Override
    public String toString() {

        return name
                + " | Rooms: "
                + rooms
                + " | Cost: $"
                + String.format("%.0f",
                calculateOperationalCost());
    }
}
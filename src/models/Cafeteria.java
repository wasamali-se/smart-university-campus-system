package models;

public class Cafeteria extends Facility {

    private static final long serialVersionUID = 1L;

    public Cafeteria(String id, String name, String loc) {
        super(id, name, loc, 3000.0, 100);
    }

    @Override
    public String toString() {

        return name
                + " | Daily use: "
                + usageFrequency
                + " | Cost: $"
                + String.format("%.0f", calculateOperationalCost());
    }
}
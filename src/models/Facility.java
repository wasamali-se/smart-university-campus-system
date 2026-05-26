package models;

public abstract class Facility extends CampusEntity {

    private static final long serialVersionUID = 1L;

    protected double maintenanceCost;
    protected int usageFrequency;

    public Facility(String id, String name, String loc,
                    double maint, int usage) {

        super(id, name, loc);

        this.maintenanceCost = maint;
        this.usageFrequency = usage;
    }

    @Override
    public double calculateOperationalCost() {
        return maintenanceCost + usageFrequency * 100.0;
    }
}
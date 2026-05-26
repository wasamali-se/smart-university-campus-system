package models;

public abstract class ServiceUnit extends CampusEntity {

    private static final long serialVersionUID = 1L;

    public int serviceHours;
    public int staffCount;

    public ServiceUnit(String id,
                       String name,
                       String loc,
                       int hours,
                       int staff) {

        super(id, name, loc);

        this.serviceHours = hours;
        this.staffCount = staff;
    }

    @Override
    public double calculateOperationalCost() {

        return serviceHours * 200.0
                + staffCount * 1500.0;
    }
}
package models;

import interfaces.Schedulable;

public class TransportService extends ServiceUnit
        implements Schedulable {

    private static final long serialVersionUID = 1L;

    private String route;

    public TransportService(String id,
                            String name,
                            String loc,
                            String route) {

        super(id, name, loc, 16, 8);

        this.route = route;
    }

    @Override
    public String generateSchedule() {

        return "Bus: "
                + name
                + " | Route: "
                + route
                + " | Hours: "
                + serviceHours;
    }

    @Override
    public String toString() {

        return name + " | Route: " + route;
    }
}
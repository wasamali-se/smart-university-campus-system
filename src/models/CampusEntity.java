package models;

import java.io.Serializable;

public abstract class CampusEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String entityID;
    protected String name;
    protected String location;

    public CampusEntity(String entityID, String name, String location) {
        this.entityID = entityID;
        this.name = name;
        this.location = location;
    }

    public abstract double calculateOperationalCost();

    public String getEntityID() {
        return entityID;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "[" + entityID + "] " + name + " @ " + location;
    }
}
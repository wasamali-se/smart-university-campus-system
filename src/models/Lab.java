package models;

public class Lab extends AcademicUnit {

    private static final long serialVersionUID = 1L;

    public Lab(String id, String name, String loc, int students, int equip) {
        super(id, name, loc, students, equip);
    }

    @Override
    public String toString() {
        return name + " | Equipment: " + equipment
                + " | Cost: $" + String.format("%.0f", calculateOperationalCost());
    }
}
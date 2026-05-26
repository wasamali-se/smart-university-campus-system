package models;

public abstract class AcademicUnit extends CampusEntity {

    private static final long serialVersionUID = 1L;

    protected int numStudents;
    protected int equipment;

    public AcademicUnit(String id, String name, String loc, int students, int equip) {
        super(id, name, loc);
        this.numStudents = students;
        this.equipment = equip;
    }

    @Override
    public double calculateOperationalCost() {
        return numStudents * 500.0 + equipment * 2000.0;
    }

    public int getNumStudents() {
        return numStudents;
    }
}
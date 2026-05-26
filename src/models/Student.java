package models;

public class Student extends CampusEntity {

    private static final long serialVersionUID = 1L;

    public static int totalStudents = 0;

    private String major;
    private int semester;

    public Student(String id,
                   String name,
                   String loc,
                   String major,
                   int semester) {

        super(id, name, loc);

        this.major = major;
        this.semester = semester;

        totalStudents++;
    }

    @Override
    public double calculateOperationalCost() {
        return 500.0;
    }

    public String getMajor() {
        return major;
    }

    public int getSemester() {
        return semester;
    }

    @Override
    public String toString() {

        return name
                + " | "
                + major
                + " | Sem "
                + semester;
    }
}